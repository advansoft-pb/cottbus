package pl.advansoft.cottbus.order.domain;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.advansoft.cottbus.order.domain.core.Order;
import pl.advansoft.cottbus.order.domain.event.OrderCreatedEvent;

import java.sql.Timestamp;

@Service
@Slf4j
public class OrderDomainService {

    public OrderCreatedEvent create(Order order) {
        order.initialize();
        log.info("Order with id {} was created", order.getId());
        return new OrderCreatedEvent(order, new Timestamp(System.currentTimeMillis()));
    }
}
