package pl.advansoft.cottbus.order.entity.outbox;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import pl.advansoft.cottbus.common.bl.saga.SagaStatus;
import pl.advansoft.cottbus.common.entities.outbox.OutboxEntity;

import java.sql.Timestamp;

@Entity
@Getter
@Setter
public class OrderOutbox extends OutboxEntity {

    private Timestamp processedDate;

    @Column(nullable = false)
    private SagaStatus sagaStatus;
}
