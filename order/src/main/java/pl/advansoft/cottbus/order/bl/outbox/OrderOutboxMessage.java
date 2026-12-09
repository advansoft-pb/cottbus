package pl.advansoft.cottbus.order.bl.outbox;

import lombok.Getter;
import lombok.Setter;
import pl.advansoft.cottbus.common.bl.outbox.model.AbstractOutboxMessage;
import pl.advansoft.cottbus.common.bl.saga.SagaStatus;

import java.sql.Timestamp;

@Setter
@Getter
public class OrderOutboxMessage extends AbstractOutboxMessage {
    private SagaStatus sagaStatus;
    private Timestamp processedDate;
}
