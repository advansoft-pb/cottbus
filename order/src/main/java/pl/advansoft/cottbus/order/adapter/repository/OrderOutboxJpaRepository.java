package pl.advansoft.cottbus.order.adapter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.advansoft.cottbus.common.bl.outbox.model.OutboxStatus;
import pl.advansoft.cottbus.common.bl.saga.SagaStatus;
import pl.advansoft.cottbus.order.entity.outbox.OrderOutbox;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderOutboxJpaRepository extends JpaRepository<OrderOutbox, UUID> {
    List<OrderOutbox> findByMessageTypeAndOutboxStatusAndSagaStatusIn(String messageType, OutboxStatus outboxStatus, List<SagaStatus> sagaStatuses);
}
