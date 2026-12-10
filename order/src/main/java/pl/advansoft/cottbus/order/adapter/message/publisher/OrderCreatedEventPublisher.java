package pl.advansoft.cottbus.order.adapter.message.publisher;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.bl.config.OrderServiceConfigProperties;
import pl.advansoft.cottbus.order.bl.outbox.dto.OrderCreatedOutboxMessage;
import pl.advansoft.cottbus.order.kafka.config.producer.KafkaPublisher;
import pl.advansoft.cottbus.order.kafka.model.event.OrderCreatedEventDtoKafka;

import java.util.function.Consumer;

@Slf4j
@Component
public class OrderCreatedEventPublisher {

    private final OutputMessagingKafkaDataMapper outputMessagingKafkaDataMapper;
    private final OrderServiceConfigProperties orderServiceConfigProperties;
    private final KafkaPublisher kafkaPublisher;

    public OrderCreatedEventPublisher(OutputMessagingKafkaDataMapper outputMessagingKafkaDataMapper,
                                      OrderServiceConfigProperties orderServiceConfigProperties,
                                      KafkaPublisher kafkaPublisher) {
        this.outputMessagingKafkaDataMapper = outputMessagingKafkaDataMapper;
        this.orderServiceConfigProperties = orderServiceConfigProperties;
        this.kafkaPublisher = kafkaPublisher;
    }

    public void publish(OrderCreatedOutboxMessage outboxMessage, Consumer<OrderCreatedOutboxMessage> outboxCallback) {
        String orderId = outboxMessage.getAggregateId().toString();
        String sagaId = outboxMessage.getSagaId().toString();
        try {
            OrderCreatedEventDtoKafka orderCreatedEventDtoKafka
                    = outputMessagingKafkaDataMapper.orderCreatedOutboxMessageToOrderCreatedEventDtoKafka(outboxMessage);
            kafkaPublisher.send(orderServiceConfigProperties.getOrderCreatedEventsTopicName(),
                    sagaId, orderCreatedEventDtoKafka, outboxMessage, outboxCallback);
        } catch (Exception e) {
            log.error("Error while sending OrderCreatedEvent message to Kafka. "
                    + "Order ID: {} and Saga ID: {} error: {}", orderId, sagaId, e.getMessage());
        }
    }
}
