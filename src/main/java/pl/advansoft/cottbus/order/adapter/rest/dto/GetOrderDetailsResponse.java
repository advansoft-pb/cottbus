package pl.advansoft.cottbus.order.adapter.rest.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record GetOrderDetailsResponse(
        UUID id,
        String text
) {
}
