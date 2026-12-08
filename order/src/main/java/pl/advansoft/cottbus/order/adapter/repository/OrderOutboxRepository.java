package pl.advansoft.cottbus.order.adapter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.advansoft.cottbus.order.bl.outbox.dto.OrderCreatedOutboxMessage;
import pl.advansoft.cottbus.order.entity.outbox.OrderOutbox;

import java.util.UUID;

@Repository
public class OrderOutboxRepository {
    private final OrderOutboxJpaRepository orderOutboxJpaRepository;

    public OrderOutboxRepository(OrderOutboxJpaRepository orderOutboxJpaRepository) {
        this.orderOutboxJpaRepository = orderOutboxJpaRepository;
    }

    public void save(OrderCreatedOutboxMessage msq) {
    }
}

@Repository
interface OrderOutboxJpaRepository extends JpaRepository<OrderOutbox, UUID> {
}