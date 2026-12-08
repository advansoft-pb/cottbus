package pl.advansoft.cottbus.order.bl.outbox.dto;

import lombok.Getter;
import lombok.Setter;
import pl.advansoft.cottbus.order.bl.outbox.OrderOutboxMessage;

@Setter
@Getter
public class OrderCreatedOutboxMessage extends OrderOutboxMessage {
}
