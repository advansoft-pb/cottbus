package pl.advansoft.cottbus.order.bl.command;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.cottbus.common.domain.OrderId;
import pl.advansoft.cottbus.order.adapter.repository.OrderRepository;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.domain.core.Order;
import pl.advansoft.cottbus.order.entity.OrderEntity;
import pl.advansoft.cottbus.order.entity.OrderEntityCommandMapper;

@Slf4j
@Component
public class OrderCreateCommandHandler {

    private final OrderCommandMapper orderCommandMapper;
    private final OrderRepository orderRepository;
    private final OrderEntityCommandMapper orderEntityCommandMapper;

    public OrderCreateCommandHandler(OrderCommandMapper orderCommandMapper,
                                     OrderRepository orderRepository,
                                     OrderEntityCommandMapper orderEntityCommandMapper) {
        this.orderCommandMapper = orderCommandMapper;
        this.orderRepository = orderRepository;
        this.orderEntityCommandMapper = orderEntityCommandMapper;
    }

    @Transactional
    public OrderId createOrder(CreateOrderCommand createOrderCommand) {

        Order order = orderCommandMapper.createOrderCommandToOrder(createOrderCommand);
        order.initialize();
        OrderId orderId = order.getId();

        OrderEntity orderEntity = orderEntityCommandMapper.orderToOrderEntity(order);
        orderRepository.save(orderEntity);

        log.info("Order created id: {}", orderId.id());

        return orderId;
    }
}
