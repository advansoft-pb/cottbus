package pl.advansoft.cottbus.order.kafka.config.producer;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.kafka.config.serialization.MessageKafkaDto;

@Component
public class KafkaPublisher<V extends MessageKafkaDto<?>> {
}
