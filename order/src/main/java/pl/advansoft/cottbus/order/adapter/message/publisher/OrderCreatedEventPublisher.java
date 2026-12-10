package pl.advansoft.cottbus.order.adapter.message.publisher;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.bl.config.OrderServiceConfigProperties;
import pl.advansoft.cottbus.order.bl.outbox.dto.OrderCreatedOutboxMessage;
import pl.advansoft.cottbus.order.kafka.config.producer.KafkaOutboxCallbackHelper;
import pl.advansoft.cottbus.order.kafka.config.producer.KafkaPublisher;
import pl.advansoft.cottbus.order.kafka.model.event.OrderCreatedEventDtoKafka;
import pl.advansoft.cottbus.order.util.concurrent.ListenableFutureCallback;

import java.util.function.Consumer;

@Slf4j
@Component
public class OrderCreatedEventPublisher {

    private final OutputMessagingKafkaDataMapper outputMessagingKafkaDataMapper;
    private final OrderServiceConfigProperties orderServiceConfigProperties;
    private final KafkaPublisher<OrderCreatedEventDtoKafka> kafkaPublisher;
    private final KafkaOutboxCallbackHelper kafkaOutboxCallbackHelper;

    public OrderCreatedEventPublisher(OutputMessagingKafkaDataMapper outputMessagingKafkaDataMapper,
                                      OrderServiceConfigProperties orderServiceConfigProperties,
                                      KafkaPublisher<OrderCreatedEventDtoKafka> kafkaPublisher,
                                      KafkaOutboxCallbackHelper kafkaOutboxCallbackHelper) {
        this.outputMessagingKafkaDataMapper = outputMessagingKafkaDataMapper;
        this.orderServiceConfigProperties = orderServiceConfigProperties;
        this.kafkaPublisher = kafkaPublisher;
        this.kafkaOutboxCallbackHelper = kafkaOutboxCallbackHelper;
    }

    public void publish(OrderCreatedOutboxMessage outboxMessage, Consumer<OrderCreatedOutboxMessage> outboxCallback) {
        String orderId = outboxMessage.getAggregateId().toString();
        String sagaId = outboxMessage.getSagaId().toString();
        try {
            OrderCreatedEventDtoKafka orderCreatedEventDtoKafka
                    = outputMessagingKafkaDataMapper.orderCreatedOutboxMessageToOrderCreatedEventDtoKafka(outboxMessage);
            ListenableFutureCallback<SendResult<String, OrderCreatedEventDtoKafka>> kafkaCallback
                    = kafkaOutboxCallbackHelper.getKafkaCallback(orderServiceConfigProperties.getOrderCreatedEventsTopicName(),
                    orderId, orderCreatedEventDtoKafka.getClass().getSimpleName(), outboxMessage, outboxCallback);
            kafkaPublisher.send(orderServiceConfigProperties.getOrderCreatedEventsTopicName(),
                    sagaId, orderCreatedEventDtoKafka, kafkaCallback);
        } catch (Exception e) {
            log.error("Error while sending OrderCreatedEvent message to Kafka. "
                    + "Order ID: {} and Saga ID: {} error: {}", orderId, sagaId, e.getMessage());
        }
    }
}
