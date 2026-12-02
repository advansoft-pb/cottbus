package pl.advansoft.cottbus.order.bl.query;

import java.util.UUID;

public record OrderProjection(
        UUID id,
        String text
) {
}
