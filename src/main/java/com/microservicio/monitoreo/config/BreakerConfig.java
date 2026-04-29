package com.microservicio.monitoreo.config;

import io.github.resilience4j.common.circuitbreaker.configuration.CircuitBreakerConfigCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class BreakerConfig {

    @Bean
    public CircuitBreakerConfigCustomizer msReportesCustomizer() {
        return CircuitBreakerConfigCustomizer
                .of("ms-reportes", builder -> builder
                        .slidingWindowSize(10)
                        .failureRateThreshold(50)
                        .waitDurationInOpenState(Duration.ofSeconds(10)));
    }
}