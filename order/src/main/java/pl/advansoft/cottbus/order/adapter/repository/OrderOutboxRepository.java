package pl.advansoft.cottbus.order.adapter.repository;

import org.springframework.stereotype.Repository;
import pl.advansoft.cottbus.common.bl.outbox.model.OutboxStatus;
import pl.advansoft.cottbus.common.bl.saga.SagaStatus;
import pl.advansoft.cottbus.order.bl.outbox.OrderOutboxMessage;
import pl.advansoft.cottbus.order.entity.outbox.OrderOutbox;
import pl.advansoft.cottbus.order.entity.outbox.OrderOutboxEntityMapper;

import java.util.Arrays;
import java.util.List;

@Repository
public class OrderOutboxRepository {

    private final OrderOutboxEntityMapper orderOutboxEntityMapper;
    private final OrderOutboxJpaRepository orderOutboxJpaRepository;

    public OrderOutboxRepository(OrderOutboxEntityMapper orderOutboxEntityMapper,
                                 OrderOutboxJpaRepository orderOutboxJpaRepository) {
        this.orderOutboxEntityMapper = orderOutboxEntityMapper;
        this.orderOutboxJpaRepository = orderOutboxJpaRepository;
    }

    public void save(OrderOutboxMessage outboxMessage) {
        OrderOutbox entity = orderOutboxEntityMapper.orderOutboxMessageToOrderOutboxEntity(outboxMessage);
        orderOutboxJpaRepository.save(entity);
    }

    public <G extends OrderOutboxMessage> List<G> findByMessageTypeAndOutboxStatusAndSagaStatus(Class<G> outboxMessageClass, OutboxStatus outboxStatus, SagaStatus... sagaStatus) {
        return orderOutboxJpaRepository.findByMessageTypeAndOutboxStatusAndSagaStatusIn(outboxMessageClass.getSimpleName(), outboxStatus, Arrays.asList(sagaStatus))
                .stream()
                .map(entity -> orderOutboxEntityMapper.orderOutboxEntityToOrderOutboxMessage(entity, outboxMessageClass))
                .toList();
    }
}
