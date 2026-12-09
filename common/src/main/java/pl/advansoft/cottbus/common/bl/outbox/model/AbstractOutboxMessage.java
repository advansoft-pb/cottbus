package pl.advansoft.cottbus.common.bl.outbox.model;

import lombok.*;

import java.sql.Timestamp;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class AbstractOutboxMessage<P extends OutboxPayload> {
    private UUID id;
    private Timestamp createdDate;
    private Timestamp sendDate;
    private UUID aggregateId;
    private String aggregateName;
    private UUID sagaId;
    private OutboxStatus outboxStatus;
    private P payload;
    private int version;
}
