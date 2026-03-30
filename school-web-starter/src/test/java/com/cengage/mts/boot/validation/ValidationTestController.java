package com.cengage.mts.boot.validation;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class ValidationTestController {
    private final ValidationTestComponent component;

    @PostMapping("/validate/complex/{date}")
    public void validate(
        @Email @Size(max = 9, message = "Email value is too long") @RequestHeader("X-Email") String email,
        @Positive @Min(-1) @RequestParam("size") int size,
        @Past(message = "{violations.past.date}") @PathVariable(name = "date") LocalDate date,
        @NotEmpty @CookieValue(name = "JSESSIONID", required = false) String session,
        @Valid @RequestBody ValidationBody body
    ) {
        component.validate(size);
    }

    @PostMapping("/validate/collections")
    public void validate(
        @RequestHeader("X-Emails")
        @Size(max = 1) List<@Email @Size(max = 9, message = "Email value is too long") String> emails,
        @Size(min = 3) @RequestParam(name = "size", required = false) List<@Positive @Min(-1) Integer> sizes,
        @Size(max = 1) @RequestBody List<@Valid ValidationBody> body
    ) {
        component.validate(sizes.get(0));
    }

    @PostMapping("/validate/optional-body")
    public void validate(
        @Valid @NotNull @RequestBody(required = false) ValidationBody body
    ) {
        log.info("Request is valid");
    }

    @PostMapping("/validate/required-cookie")
    public void validate(
        @CookieValue(name = "JSESSIONID") String session
    ) {
        log.info("Request is valid");
    }

    @PostMapping("/validate/query-as-map")
    public void validateRequestParamMap(
        @Size(min = 2) @RequestParam MultiValueMap<String, String> params
    ) {
        log.info("Request is valid");
    }

    @PostMapping("/validate/body-only")
    public void validateOnlyBody(@Valid @RequestBody ValidationBody body) {
        log.info("Request is valid");
    }

    @PostMapping("/validate/nested-collections")
    public void validateNestedCollections(@Valid @RequestBody NestedCollectionBody body) {
        log.info("Request is valid");
    }

    record ValidationBody(
        @NotBlank @Email @Size(max = 8) String email,
        @NotNull NestedBody nested,
        @Valid @NotNull NestedBody nested1
    ) {
    }

    record NestedBody(@NotBlank String name) {
    }

    record NestedCollectionBody(@Size(min = 2) List<@NotEmpty String> list, @Valid @NotNull NestedCollection nested) {
    }

    record NestedCollection(@Size(min = 2) List<@NotEmpty String> list) {
    }
}
