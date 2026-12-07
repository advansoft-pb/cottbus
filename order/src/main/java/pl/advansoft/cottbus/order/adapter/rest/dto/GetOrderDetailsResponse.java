package pl.advansoft.cottbus.order.adapter.rest.dto;

import lombok.Builder;
import pl.advansoft.cottbus.common.domain.OrderStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Builder
public record GetOrderDetailsResponse(
        UUID orderId,
        UUID customerId,
        UUID restaurantId,
        BigDecimal price,
        OrderStatus status,
        List<String> failureMessages,
        OrderAddressDto address,
        List<BasketItemDto> items
) {
    @Builder
    public record OrderAddressDto(
            UUID id,
            String street,
            String postalCode,
            String city,
            String houseNo
    ) {
    }

    @Builder
    public record BasketItemDto(
            Integer itemNumber,
            UUID productId,
            Integer quantity,
            BigDecimal price,
            BigDecimal totalPrice
    ) {
    }
}
