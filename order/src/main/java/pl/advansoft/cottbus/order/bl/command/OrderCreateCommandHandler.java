package pl.advansoft.cottbus.order.bl.command;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.cottbus.common.domain.OrderId;
import pl.advansoft.cottbus.order.adapter.repository.OrderEntityRepository;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.domain.core.Order;

@Slf4j
@Component
public class OrderCreateCommandHandler {

    private final OrderCommandMapper orderCommandMapper;
    private final OrderEntityRepository orderEntityRepository;

    public OrderCreateCommandHandler(OrderCommandMapper orderCommandMapper,
                                     OrderEntityRepository orderEntityRepository) {
        this.orderCommandMapper = orderCommandMapper;
        this.orderEntityRepository = orderEntityRepository;
    }

    @Transactional
    public OrderId createOrder(CreateOrderCommand createOrderCommand) {
        Order order = orderCommandMapper.createOrderCommandToOrder(createOrderCommand);
        order.initialize();
        OrderId orderId = order.getId();

        orderEntityRepository.save(order);

        log.info("Order created id: {}", orderId.id());

        return orderId;
    }
}
