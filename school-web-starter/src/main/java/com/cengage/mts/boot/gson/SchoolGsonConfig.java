package com.cengage.mts.boot.gson;

import com.cengage.mts.boot.gson.adapters.StringValueAdapter;
import com.cengage.mts.boot.gson.adapters.ZoneIdTypeAdapter;
import com.google.gson.GsonBuilder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.gson.GsonAutoConfiguration;
import org.springframework.boot.autoconfigure.gson.GsonBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.Year;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.function.Function;

// TODO - split into new module?

@Configuration
@ConditionalOnClass(GsonAutoConfiguration.class)
public class SchoolGsonConfig {

    @Bean
    public GsonBuilderCustomizer schoolGsonBuilderCustomizer() {
        return gsonBuilder -> {
            gsonBuilder.setPrettyPrinting();
            registerParsed(gsonBuilder, Duration.class, Duration::parse);
            registerParsed(gsonBuilder, Instant.class, Instant::parse);
            registerParsed(gsonBuilder, LocalDate.class, LocalDate::parse);
            registerParsed(gsonBuilder, LocalDateTime.class, LocalDateTime::parse);
            registerParsed(gsonBuilder, LocalTime.class, LocalTime::parse);
            registerParsed(gsonBuilder, MonthDay.class, MonthDay::parse);
            registerParsed(gsonBuilder, OffsetDateTime.class, OffsetDateTime::parse);
            registerParsed(gsonBuilder, OffsetTime.class, OffsetTime::parse);
            registerParsed(gsonBuilder, Period.class, Period::parse);
            registerParsed(gsonBuilder, Year.class, Year::parse);
            registerParsed(gsonBuilder, YearMonth.class, YearMonth::parse);
            registerParsed(gsonBuilder, ZonedDateTime.class, ZonedDateTime::parse);
            // ZoneId Descendants: ZoneRegion(package scope), ZoneOffset
            gsonBuilder.registerTypeAdapter(ZoneId.class, new ZoneIdTypeAdapter());
            registerParsed(gsonBuilder, ZoneOffset.class, ZoneOffset::of);
        };
    }

    private static <T> void registerParsed(GsonBuilder builder, Class<T> type, Function<String, T> parser) {
        builder.registerTypeAdapter(type, StringValueAdapter.parsed(parser));
    }

}
