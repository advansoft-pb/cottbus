package pl.advansoft.cottbus.order.domain.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import pl.advansoft.cottbus.common.domain.event.DomainEvent;
import pl.advansoft.cottbus.order.domain.core.Order;

import java.sql.Timestamp;

@AllArgsConstructor
@Getter
public abstract class OrderEvent implements DomainEvent<Order> {

    private final Order order;
    private final Timestamp createdAt;
}
