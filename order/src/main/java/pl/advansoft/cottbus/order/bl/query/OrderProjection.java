package pl.advansoft.cottbus.order.bl.query;

import lombok.Builder;
import pl.advansoft.cottbus.common.domain.OrderStatus;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Builder
public record OrderProjection(
        UUID id,
        UUID customerId,
        UUID restaurantId,
        BigDecimal price,
        OrderStatus status,
        Timestamp creationDate,
        List<String> failureMessages,
        OrderAddressProjection deliveryAddress,
        List<BasketItemProjection> basket
) {
}
