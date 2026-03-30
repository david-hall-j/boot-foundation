package com.cengage.mts.boot.validation;

import jakarta.validation.constraints.Max;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Slf4j
@Component
@Validated
public class ValidationTestComponent {
    public void validate(@Max(12) int size) {
        log.info("Input is valid - {}!", size);
    }
}
