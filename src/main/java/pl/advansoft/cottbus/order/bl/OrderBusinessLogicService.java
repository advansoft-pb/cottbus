package pl.advansoft.cottbus.order.bl;

import org.springframework.stereotype.Service;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderResponse;
import pl.advansoft.cottbus.order.bl.command.OrderCreateCommandHandler;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.bl.query.GetOrderQueryHandler;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;

import java.util.UUID;

@Service
public class OrderBusinessLogicService {

    private final GetOrderQueryHandler getOrderQueryHandler;
    private final OrderCreateCommandHandler orderCreateCommandHandler;

    public OrderBusinessLogicService(GetOrderQueryHandler getOrderQueryHandler, OrderCreateCommandHandler orderCreateCommandHandler) {
        this.getOrderQueryHandler = getOrderQueryHandler;
        this.orderCreateCommandHandler = orderCreateCommandHandler;
    }

    public OrderProjection get(UUID orderId) {
        return getOrderQueryHandler.getOrderById(orderId);
    }

    public CreateOrderResponse create(CreateOrderCommand createOrderCommand) {
        return orderCreateCommandHandler.createOrder(createOrderCommand);
    }
}
