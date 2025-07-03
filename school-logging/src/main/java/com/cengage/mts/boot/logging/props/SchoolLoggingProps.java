package com.cengage.mts.boot.logging.props;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("school.boot.logging")
public class SchoolLoggingProps {

    private String preset; // enum?

}
