package pl.advansoft.cottbus.order.domain.core;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import pl.advansoft.cottbus.common.domain.OrderId;
import pl.advansoft.cottbus.common.domain.OrderStatus;

import java.time.Instant;
import java.util.UUID;

import static java.time.Instant.now;

@AllArgsConstructor
@Builder
@Getter
public class Order {
    private OrderId id;
    private String text;
    private OrderStatus status;
    private Instant creationDate;

    public void initialize() {
        id = new OrderId(UUID.randomUUID());
        status = OrderStatus.PENDING;
        creationDate = now();
    }
}
