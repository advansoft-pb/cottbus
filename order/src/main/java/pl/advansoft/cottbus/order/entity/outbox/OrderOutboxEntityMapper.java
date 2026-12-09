package pl.advansoft.cottbus.order.entity.outbox;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.common.entities.outbox.OutboxEntityMapper;
import pl.advansoft.cottbus.common.entities.outbox.OutboxPayloadHelper;
import pl.advansoft.cottbus.order.bl.outbox.OrderOutboxMessage;

@Component
public class OrderOutboxEntityMapper extends OutboxEntityMapper<OrderOutbox> {

    public OrderOutboxEntityMapper(OutboxPayloadHelper outboxPayloadHelper) {
        super(outboxPayloadHelper);
    }

    public <G extends OrderOutboxMessage> G orderOutboxEntityToOrderOutboxMessage(OrderOutbox outboxEntity, Class<G> outboxMessageClass) {
        G outboxMessage = super.outboxEntityToOutboxMessage(outboxEntity, outboxMessageClass);
        outboxMessage.setSagaStatus(outboxEntity.getSagaStatus());
        outboxMessage.setProcessedDate(outboxEntity.getProcessedDate());
        return outboxMessage;
    }

    public <G extends OrderOutboxMessage> OrderOutbox orderOutboxMessageToOrderOutboxEntity(G outboxMessage) {
        OrderOutbox orderOutboxEntity = super.outboxMessageToOutboxEntity(outboxMessage, OrderOutbox.class);
        orderOutboxEntity.setMessageType(outboxMessage.getClass().getSimpleName());
        orderOutboxEntity.setSagaStatus(outboxMessage.getSagaStatus());
        orderOutboxEntity.setProcessedDate(outboxMessage.getProcessedDate());
        return orderOutboxEntity;
    }
}
