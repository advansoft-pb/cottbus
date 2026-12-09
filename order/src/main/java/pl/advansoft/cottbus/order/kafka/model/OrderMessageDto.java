package pl.advansoft.cottbus.order.kafka.model;

import lombok.Builder;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

@Builder
public record OrderMessageDto(
        String orderId,
        String customerId,
        String restaurantId,
        BigDecimal price,
        List<BasketItemMessageDto> basket,
        OrderAddressMessageDto deliveryAddress,
        String status,
        Timestamp creationDate,
        String failureMessages
) implements Serializable {
}
