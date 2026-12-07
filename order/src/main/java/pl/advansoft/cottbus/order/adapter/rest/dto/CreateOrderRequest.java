package pl.advansoft.cottbus.order.adapter.rest.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateOrderRequest(
        @NotNull UUID customerId,
        @NotNull UUID restaurantId,
        @NotNull BigDecimal price,
        @NotNull CreateOrderAddressRequest address
) {
    public record CreateOrderAddressRequest(
            @NotNull String street,
            @NotNull String postalCode,
            @NotNull String city,
            @NotNull String houseNo
    ) {
    }
}
