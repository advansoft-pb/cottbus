package pl.advansoft.cottbus.order.kafka.config.producer;

import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.KafkaException;
import org.springframework.kafka.core.KafkaProducerException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.common.bl.outbox.model.OutboxStatus;
import pl.advansoft.cottbus.order.bl.outbox.dto.OrderCreatedOutboxMessage;
import pl.advansoft.cottbus.order.kafka.model.event.OrderCreatedEventDtoKafka;

import java.sql.Timestamp;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

@Slf4j
@Component
public class KafkaPublisher {

    private final KafkaTemplate<String, OrderCreatedEventDtoKafka> kafkaTemplate;

    public KafkaPublisher(KafkaTemplate<String, OrderCreatedEventDtoKafka> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String topicName, String key, OrderCreatedEventDtoKafka message, OrderCreatedOutboxMessage outboxMessage, Consumer<OrderCreatedOutboxMessage> outboxCallback) {
        log.info("Sending message={} to topic={}", message, topicName);
        try {
            CompletableFuture<SendResult<String, OrderCreatedEventDtoKafka>> kafkaResultFuture = kafkaTemplate.send(topicName, key, message);

            kafkaResultFuture.whenComplete((result, ex) -> {
                if (ex == null) {
                    log.info("Sending to Kafka");
                    outboxMessage.setSendDate(new Timestamp(System.currentTimeMillis()));
                    outboxMessage.setOutboxStatus(OutboxStatus.COMPLETED);
                } else {
                    log.error("Error while sending to Kafka", ex);
                    outboxMessage.setOutboxStatus(OutboxStatus.FAILED);
                }

                outboxCallback.accept(outboxMessage);
            });
        } catch (KafkaException e) {
            log.error("Error on Kafka producer with key: {}, message: {} and exception: {}", key, message, e.getMessage());
            throw new KafkaProducerException(new ProducerRecord<>(topicName, key, message),
                    "Error on Kafka producer with key: " + key + " and message: " + message, e);
        }
    }

    @PreDestroy
    public void close() {
        if (kafkaTemplate != null) {
            log.info("Closing Kafka producer!");
            kafkaTemplate.destroy();
        }
    }
}
