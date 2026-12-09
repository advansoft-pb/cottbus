package pl.advansoft.cottbus.order.bl.outbox.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.cottbus.common.bl.outbox.model.OutboxStatus;
import pl.advansoft.cottbus.common.bl.outbox.scheduler.OutboxScheduler;
import pl.advansoft.cottbus.common.bl.saga.SagaStatus;
import pl.advansoft.cottbus.order.adapter.message.publisher.OrderCreatedEventPublisher;
import pl.advansoft.cottbus.order.adapter.repository.OrderOutboxRepository;
import pl.advansoft.cottbus.order.bl.outbox.dto.OrderCreatedOutboxMessage;

import java.util.List;

@Component
public class OrderCreatedOutboxScheduler implements OutboxScheduler {

    private final OrderCreatedEventPublisher orderCreatedEventPublisher;
    private final OrderOutboxRepository orderOutboxRepository;

    public OrderCreatedOutboxScheduler(OrderCreatedEventPublisher orderCreatedEventPublisher,
                                       OrderOutboxRepository orderOutboxRepository) {
        this.orderCreatedEventPublisher = orderCreatedEventPublisher;
        this.orderOutboxRepository = orderOutboxRepository;
    }

    @Transactional
    @Scheduled(initialDelayString = "${cottbus-order.outbox-scheduler-initial-delay}",
            fixedDelayString = "${cottbus-order.outbox-scheduler-fixed-rate}")
    @Override
    public void processOutboxMessage() {
        List<OrderCreatedOutboxMessage> orderCreatedOutboxMessages =
                orderOutboxRepository.findByMessageTypeAndOutboxStatusAndSagaStatus(OrderCreatedOutboxMessage.class,
                        OutboxStatus.STARTED, SagaStatus.STARTED);

        if (!orderCreatedOutboxMessages.isEmpty()) {
            orderCreatedOutboxMessages.forEach(outboxMessage ->
                    orderCreatedEventPublisher.publish(outboxMessage, orderOutboxRepository::save)
            );
        }
    }
}
