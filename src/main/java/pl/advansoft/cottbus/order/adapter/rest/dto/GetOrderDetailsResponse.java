package pl.advansoft.cottbus.order.adapter.rest.dto;

import java.util.UUID;

public record GetOrderDetailsResponse(
        UUID id,
        String text
) {
}
