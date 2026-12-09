package pl.advansoft.cottbus.order.domain.event;

import pl.advansoft.cottbus.order.domain.core.Order;

import java.sql.Timestamp;

public class OrderCreatedEvent extends OrderEvent {
    public OrderCreatedEvent(Order order, Timestamp createdAt) {
        super(order, createdAt);
    }
}
