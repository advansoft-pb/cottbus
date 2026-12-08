package pl.advansoft.cottbus.order.entity.outbox;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import pl.advansoft.cottbus.common.bl.saga.SagaStatus;
import pl.advansoft.cottbus.common.entities.outbox.OutboxEntity;

import java.time.Instant;

@Entity
@Getter
@Setter
public class OrderOutbox extends OutboxEntity {

    private Instant processedDate;

    @Column(nullable = false)
    private SagaStatus sagaStatus;
}
