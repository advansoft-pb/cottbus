package pl.advansoft.cottbus.order.kafka.model.event;

import pl.advansoft.cottbus.order.kafka.config.serialization.MessageKafkaDto;
import pl.advansoft.cottbus.order.kafka.model.OrderMessageDto;

import java.time.Instant;

public class OrderCreatedEventDtoKafka extends MessageKafkaDto<OrderMessageDto> {
    public OrderCreatedEventDtoKafka(OrderMessageDto orderMessageDto, String itemId, Instant createdAt, String sagaId) {
        super(itemId, createdAt, orderMessageDto, sagaId);
    }
}
