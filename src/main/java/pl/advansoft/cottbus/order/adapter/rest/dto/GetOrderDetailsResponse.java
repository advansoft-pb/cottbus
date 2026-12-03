package pl.advansoft.cottbus.order.adapter.rest.dto;

import lombok.Builder;
import pl.advansoft.cottbus.common.domain.OrderStatus;

import java.util.UUID;

@Builder
public record GetOrderDetailsResponse(
        UUID id,
        String text,
        OrderStatus status
) {
}
