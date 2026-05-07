package com.microservicio.monitoreo.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
@ConditionalOnProperty(name = "kafka.enabled", havingValue = "true")
public class KafkaConfig {

    public static final String MONITOREO_TOPIC = "nuevo-reporte-incendio";

    @Bean
    public NewTopic monitoreoTopic() {
        return TopicBuilder.name(MONITOREO_TOPIC)
                .partitions(1)
                .replicas(1)
                .build();
    }
}
