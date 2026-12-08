package pl.advansoft.cottbus.common.bl.outbox.model;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class AbstractOutboxMessage {
    private UUID id;
    private Instant createdDate;
    private Instant sendDate;
    private UUID aggregateId;
    private String aggregateName;
    private UUID sagaId;
    private OutboxStatus outboxStatus;
    private OutboxPayload payload;
    private int version;
}
