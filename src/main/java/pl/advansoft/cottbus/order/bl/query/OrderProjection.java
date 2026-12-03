package pl.advansoft.cottbus.order.bl.query;

import lombok.Builder;
import pl.advansoft.cottbus.common.domain.OrderStatus;

import java.time.Instant;
import java.util.UUID;

@Builder
public record OrderProjection(
        UUID id,
        String text,
        OrderStatus status,
        Instant creationDate
) {
}
