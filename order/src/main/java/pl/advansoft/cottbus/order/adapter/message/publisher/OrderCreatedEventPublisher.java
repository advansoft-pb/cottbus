package pl.advansoft.cottbus.order.adapter.message.publisher;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.bl.config.OrderServiceConfigProperties;
import pl.advansoft.cottbus.order.bl.outbox.dto.OrderCreatedOutboxMessage;

import java.util.function.Consumer;

@Component
public class OrderCreatedEventPublisher {

    private final OrderServiceConfigProperties orderServiceConfigProperties;

    public OrderCreatedEventPublisher(OrderServiceConfigProperties orderServiceConfigProperties) {
        this.orderServiceConfigProperties = orderServiceConfigProperties;
    }

    public void publish(OrderCreatedOutboxMessage outboxMessage, Consumer<OrderCreatedOutboxMessage> outboxCallback) {
    }
}
