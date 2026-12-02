package pl.advansoft.cottbus.order.bl;

import org.springframework.stereotype.Service;
import pl.advansoft.cottbus.order.adapter.repository.OrderRepository;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderResponse;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.bl.query.GetOrderQueryHandler;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;
import pl.advansoft.cottbus.order.entity.OrderEntity;

import java.util.UUID;

@Service
public class OrderBusinessLogicService {

    private final OrderRepository orderRepository;
    private final GetOrderQueryHandler getOrderQueryHandler;

    public OrderBusinessLogicService(OrderRepository orderRepository,
                                     GetOrderQueryHandler getOrderQueryHandler) {
        this.orderRepository = orderRepository;
        this.getOrderQueryHandler = getOrderQueryHandler;
    }

    public OrderProjection get(UUID orderId) {
        return getOrderQueryHandler.getOrderById(orderId);
    }

    public CreateOrderResponse create(CreateOrderCommand createOrderCommand) {
        OrderEntity orderEntity = OrderEntity
                .builder()
                .id(UUID.randomUUID())
                .text(createOrderCommand.text())
                .build();
        orderRepository.save(orderEntity);
        return new CreateOrderResponse(orderEntity.getId());
    }
}
