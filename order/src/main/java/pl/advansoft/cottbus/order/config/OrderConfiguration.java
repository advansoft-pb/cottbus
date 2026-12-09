package pl.advansoft.cottbus.order.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pl.advansoft.cottbus.common.entities.outbox.OutboxEntityMapper;
import pl.advansoft.cottbus.common.entities.outbox.OutboxPayloadHelper;

@Configuration
public class OrderConfiguration {

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }

    @Bean
    public OutboxPayloadHelper outboxPayloadHelper(ObjectMapper objectMapper) {
        return new OutboxPayloadHelper(objectMapper);
    }

    @Bean
    public OutboxEntityMapper<?> outboxEntityMapper(OutboxPayloadHelper outboxPayloadHelper) {
        return new OutboxEntityMapper<>(outboxPayloadHelper);
    }
}
