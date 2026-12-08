package pl.advansoft.cottbus.order.domain.event;

import pl.advansoft.cottbus.order.domain.core.Order;

import java.time.Instant;

public class OrderCreatedEvent extends OrderEvent {
    public OrderCreatedEvent(Order order, Instant createdAt) {
        super(order, createdAt);
    }
}
