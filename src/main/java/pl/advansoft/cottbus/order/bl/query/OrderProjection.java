package pl.advansoft.cottbus.order.bl.query;

import lombok.Builder;

import java.util.UUID;

@Builder
public record OrderProjection(
        UUID id,
        String text
) {
}
