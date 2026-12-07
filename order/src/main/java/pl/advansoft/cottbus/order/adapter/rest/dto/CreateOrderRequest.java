package pl.advansoft.cottbus.order.adapter.rest.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record CreateOrderRequest(
        @NotNull UUID customerId,
        @NotNull UUID restaurantId,
        @NotNull BigDecimal price,
        @NotNull CreateOrderAddressRequest address,
        @NotNull List<CreateBasketItemRequest> items
) {
    public record CreateOrderAddressRequest(
            @NotNull String street,
            @NotNull String postalCode,
            @NotNull String city,
            @NotNull String houseNo
    ) {
    }

    public record CreateBasketItemRequest(
            @NotNull UUID productId,
            @NotNull Integer quantity,
            @NotNull BigDecimal price,
            @NotNull BigDecimal totalPrice
    ) {
    }
}
