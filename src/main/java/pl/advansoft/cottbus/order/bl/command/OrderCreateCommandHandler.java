package pl.advansoft.cottbus.order.bl.command;


import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.cottbus.common.domain.OrderId;
import pl.advansoft.cottbus.order.adapter.repository.OrderRepository;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.entity.OrderEntity;

import java.util.UUID;

@Component
public class OrderCreateCommandHandler {

    private final OrderRepository orderRepository;

    public OrderCreateCommandHandler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderId createOrder(CreateOrderCommand createOrderCommand) {
        OrderEntity orderEntity = OrderEntity
                .builder()
                .id(UUID.randomUUID())
                .text(createOrderCommand.text())
                .build();
        orderRepository.save(orderEntity);
        return new OrderId(orderEntity.getId());
    }
}
