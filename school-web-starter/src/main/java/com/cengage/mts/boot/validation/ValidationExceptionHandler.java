package com.cengage.mts.boot.validation;

import jakarta.annotation.Nullable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.core.MethodParameter;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.util.StringUtils;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.validation.method.ParameterErrors;
import org.springframework.validation.method.ParameterValidationResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestCookieException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import static java.util.stream.Collectors.flatMapping;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;
import static java.util.stream.Collectors.toSet;

@Slf4j
@Order(Ordered.LOWEST_PRECEDENCE + 1)
@RestControllerAdvice
@RequiredArgsConstructor
class ValidationExceptionHandler {
    private final SchoolValidationProperties properties;

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ValidationError handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        if (!properties.isEnabled()) {
            return ValidationError.badRequest();
        }
        val violations = e.getAllErrors().stream()
            .map(InputViolation::fromObjectError)
            .collect(
                groupingBy(
                    InputViolation::property,
                    mapping(
                        InputViolation::errors,
                        flatMapping(List::stream, toList())
                    )
                )
            );
        return ValidationError.badRequest(violations);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ValidationError handleMessageNotReadableException(HttpMessageNotReadableException e) {
        if (!properties.isEnabled()) {
            return ValidationError.badRequest();
        }
        return ValidationError.badRequest(Map.of(WebInputType.BODY.getPrefix(), List.of("Not readable")));
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ValidationError> handleMissingRequestHeaderException(MissingRequestHeaderException e) {
        return handleMissingRequestValue(WebInputType.HEADER, e.getHeaderName());
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ValidationError> handleMissingRequestParameterException(
        MissingServletRequestParameterException e
    ) {
        return handleMissingRequestValue(WebInputType.QUERY, e.getParameterName());
    }

    @ExceptionHandler(MissingRequestCookieException.class)
    public ResponseEntity<ValidationError> handleMissingRequestCookieException(MissingRequestCookieException e) {
        return handleMissingRequestValue(WebInputType.COOKIE, e.getCookieName());
    }

    private ResponseEntity<ValidationError> handleMissingRequestValue(WebInputType type, String valueName) {
        val body = properties.isEnabled()
            ? ValidationError.badRequest(
                Map.of(
                    buildNonIterableKey(type.getPrefix(), valueName),
                    List.of("Is required")
                )
            )
            : ValidationError.badRequest();
        return ResponseEntity.badRequest().body(body);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ValidationError handleMethodValidationException(
        HandlerMethodValidationException e
    ) {
        if (!properties.isEnabled()) {
            return ValidationError.badRequest();
        }
        val violations = e.getParameterValidationResults().stream()
            .map(InputViolation::fromValidationResult)
            .flatMap(Collection::stream)
            .collect(toMap(InputViolation::property, InputViolation::errors));
        return ValidationError.badRequest(violations);
    }

    private static String buildIterablePrefixKey(String prefix, @Nullable Integer index, String property) {
        if (index == null) {
            return buildNonIterableKey(prefix, property);
        }
        return "%s[%d].%s".formatted(prefix, index, property);
    }

    private static String buildIterablePropertyKey(String prefix, String property, @Nullable Integer index) {
        if (index == null) {
            return buildNonIterableKey(prefix, property);
        }
        return "%s.%s[%d]".formatted(prefix, property, index);
    }

    private static String buildNonIterableKey(String prefix, String property) {
        if (!StringUtils.hasText(property)) {
            return prefix;
        }
        return "%s.%s".formatted(prefix, property);
    }

    private record ValidationError(String error, @Nullable Map<String, List<String>> violations) {
        public static ValidationError badRequest(Map<String, List<String>> violations) {
            return new ValidationError(HttpStatus.BAD_REQUEST.getReasonPhrase(), violations);
        }

        public static ValidationError badRequest() {
            return new ValidationError(HttpStatus.BAD_REQUEST.getReasonPhrase(), null);
        }
    }

    private record InputViolation(String property, List<String> errors) {
        public static InputViolation fromObjectError(ObjectError error) {
            return switch (error) {
                case FieldError fieldError -> new InputViolation(
                    buildNonIterableKey(WebInputType.BODY.getPrefix(), fieldError.getField()),
                    List.of(error.getDefaultMessage())
                );
                default -> throw new IllegalStateException("Error %s not supported".formatted(error));
            };
        }

        public static List<InputViolation> fromValidationResult(ParameterValidationResult result) {
            return switch (result) {
                case ParameterErrors errors -> nestedViolations(errors);
                default -> List.of(parameterViolation(result));
            };
        }

        private static InputViolation parameterViolation(ParameterValidationResult result) {
            val input = WebInput.ofParameter(result.getMethodParameter());
            val key = buildIterablePropertyKey(
                input.type().getPrefix(),
                switch (input.type()) {
                    case QUERY -> ((RequestParam) input.annotation()).value();
                    case HEADER -> ((RequestHeader) input.annotation()).value();
                    case PATH -> ((PathVariable) input.annotation()).value();
                    case COOKIE -> ((CookieValue) input.annotation()).value();
                    case BODY -> "";
                },
                result.getContainerIndex()
            );
            val violations = result.getResolvableErrors().stream()
                .map(MessageSourceResolvable::getDefaultMessage)
                .toList();
            return new InputViolation(key, violations);
        }

        private static List<InputViolation> nestedViolations(ParameterErrors errors) {
            return errors.getFieldErrors().stream()
                .collect(groupingBy(FieldError::getField, mapping(FieldError::getDefaultMessage, toList())))
                .entrySet().stream()
                .map(
                    entry -> new InputViolation(
                        buildIterablePrefixKey(
                            WebInputType.BODY.getPrefix(),
                            errors.getContainerIndex(),
                            entry.getKey()
                        ),
                        entry.getValue()
                    )
                )
                .toList();
        }

    }

    private record WebInput(WebInputType type, Annotation annotation) {
        public static WebInput ofParameter(MethodParameter parameter) {
            val type = WebInputType.ofParameter(parameter);
            return Arrays.stream(parameter.getParameterAnnotations())
                .filter(annotation -> annotation.annotationType().equals(type.getAnnotation()))
                .map(annotation -> new WebInput(type, annotation))
                .findFirst()
                .orElseThrow();
        }
    }

    @Getter
    @RequiredArgsConstructor
    private enum WebInputType {
        QUERY(RequestParam.class, "query"),
        HEADER(RequestHeader.class, "header"),
        PATH(PathVariable.class, "path"),
        COOKIE(CookieValue.class, "cookie"),
        BODY(RequestBody.class, "body");

        private final Class<? extends Annotation> annotation;
        private final String prefix;

        public static WebInputType ofParameter(MethodParameter parameter) {
            val annotations = Arrays.stream(parameter.getParameterAnnotations())
                .map(Annotation::annotationType)
                .collect(toSet());
            return Arrays.stream(values())
                .filter(prefix -> annotations.contains(prefix.getAnnotation()))
                .findFirst()
                .orElseThrow(
                    () -> new NoSuchElementException(
                        "Input type not recognizable for parameter at index %d with annotations %s".formatted(
                            parameter.getParameterIndex(),
                            annotations.stream().map(Class::getSimpleName).toList()
                        )
                    )
                );
        }
    }

}
