package pl.advansoft.cottbus.order.bl.outbox.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import pl.advansoft.cottbus.common.bl.outbox.model.OutboxPayload;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

@Builder
public record OrderEventPayload(
        @JsonProperty String orderId,
        @JsonProperty String customerId,
        @JsonProperty String restaurantId,
        @JsonProperty BigDecimal price,
        @JsonProperty String status,
        @JsonProperty List<BasketItemPayload> basket,
        @JsonProperty OrderAddressPayload deliveryAddress,
        @JsonProperty Timestamp creationDate,
        @JsonProperty String failureMessages
) implements OutboxPayload {
}
