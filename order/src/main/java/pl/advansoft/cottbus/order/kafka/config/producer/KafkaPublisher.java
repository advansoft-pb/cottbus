package pl.advansoft.cottbus.order.kafka.config.producer;

import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.kafka.config.serialization.MessageKafkaDto;
import pl.advansoft.cottbus.order.util.concurrent.ListenableFutureCallback;

@Component
public class KafkaPublisher<V extends MessageKafkaDto<?>> {
    public void send(String topicName, String key, V message, ListenableFutureCallback<SendResult<String, V>> callback) {
    }
}
