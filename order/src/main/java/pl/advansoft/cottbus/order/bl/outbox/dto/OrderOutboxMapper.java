package pl.advansoft.cottbus.order.bl.outbox.dto;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.domain.event.OrderCreatedEvent;

@Component
public class OrderOutboxMapper {
    public OrderCreatedOutboxMessage orderCreatedEventToOrderCreatedOutboxMessage(OrderCreatedEvent orderCreatedEvent) {
        return null;
    }
}
