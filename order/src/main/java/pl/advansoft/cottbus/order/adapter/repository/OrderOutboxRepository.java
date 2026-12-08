package pl.advansoft.cottbus.order.adapter.repository;

import org.springframework.stereotype.Repository;
import pl.advansoft.cottbus.order.bl.outbox.OrderOutboxMessage;
import pl.advansoft.cottbus.order.entity.outbox.OrderOutbox;
import pl.advansoft.cottbus.order.entity.outbox.OrderOutboxEntityMapper;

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
}
