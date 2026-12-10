package pl.advansoft.cottbus.order.kafka.config.producer;

import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.KafkaException;
import org.springframework.kafka.core.KafkaProducerException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.kafka.config.serialization.MessageKafkaDto;
import pl.advansoft.cottbus.order.util.concurrent.ListenableFutureCallback;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
public class KafkaPublisher<V extends MessageKafkaDto<?>> {

    private final KafkaTemplate<String, V> kafkaTemplate;

    public KafkaPublisher(KafkaTemplate<String, V> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String topicName, String key, V message, ListenableFutureCallback<SendResult<String, V>> callback) {
        log.info("Sending message={} to topic={}", message, topicName);
        try {
            CompletableFuture<SendResult<String, V>> kafkaResultFuture = kafkaTemplate.send(topicName, key, message);
//          kafkaResultFuture.addCallback(callback);
        } catch (KafkaException e) {
            log.error("Error on kafka producer with key: {}, message: {} and exception: {}", key, message,
                    e.getMessage());
            throw new KafkaProducerException(new ProducerRecord<>(topicName, key, message),
                    "Error on kafka producer with key: " + key + " and message: " + message, e);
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
