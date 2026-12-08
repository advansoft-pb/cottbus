package pl.advansoft.cottbus.order.bl.command;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.cottbus.common.domain.OrderId;
import pl.advansoft.cottbus.order.adapter.repository.OrderEntityRepository;
import pl.advansoft.cottbus.order.adapter.repository.OrderOutboxRepository;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.bl.outbox.dto.OrderCreatedOutboxMessage;
import pl.advansoft.cottbus.order.bl.outbox.dto.OrderOutboxMapper;
import pl.advansoft.cottbus.order.domain.OrderDomainService;
import pl.advansoft.cottbus.order.domain.core.Order;
import pl.advansoft.cottbus.order.domain.event.OrderCreatedEvent;

@Slf4j
@Component
public class OrderCreateCommandHandler {

    private final OrderCommandMapper orderCommandMapper;
    private final OrderDomainService orderDomainService;
    private final OrderEntityRepository orderEntityRepository;
    private final OrderOutboxMapper orderOutboxMapper;
    private final OrderOutboxRepository outboxRepository;


    public OrderCreateCommandHandler(OrderCommandMapper orderCommandMapper,
                                     OrderDomainService orderDomainService,
                                     OrderEntityRepository orderEntityRepository,
                                     OrderOutboxMapper orderOutboxMapper,
                                     OrderOutboxRepository outboxRepository) {
        this.orderCommandMapper = orderCommandMapper;
        this.orderDomainService = orderDomainService;
        this.orderEntityRepository = orderEntityRepository;
        this.orderOutboxMapper = orderOutboxMapper;
        this.outboxRepository = outboxRepository;
    }

    @Transactional
    public OrderId createOrder(CreateOrderCommand createOrderCommand) {
        Order order = orderCommandMapper.createOrderCommandToOrder(createOrderCommand);
        OrderCreatedEvent orderCreatedEvent = orderDomainService.create(order);
        orderEntityRepository.save(order);

        OrderCreatedOutboxMessage orderCreatedOutboxMessage =
                orderOutboxMapper.orderCreatedEventToOrderCreatedOutboxMessage(orderCreatedEvent);
        outboxRepository.save(orderCreatedOutboxMessage);

        OrderId orderId = orderCreatedEvent.getOrder().getId();
        log.info("Order created id: {}", orderId.id());
        return orderId;
    }
}
