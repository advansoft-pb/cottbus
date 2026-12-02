package pl.advansoft.cottbus.order.bl;

import org.springframework.stereotype.Service;
import pl.advansoft.cottbus.order.adapter.repository.OrderRepository;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderResponse;
import pl.advansoft.cottbus.order.adapter.rest.dto.GetOrderDetailsResponse;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;
import pl.advansoft.cottbus.order.entity.OrderEntity;

import java.util.UUID;

@Service
public class OrderBusinessLogicService {

    private final OrderRepository orderRepository;

    public OrderBusinessLogicService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderProjection get(UUID orderId) {
        OrderEntity orderEntity = orderRepository.findById(orderId).orElse(new OrderEntity());
        return new OrderProjection(orderEntity.getId(), orderEntity.getText());
    }

    public CreateOrderResponse create(CreateOrderCommand createOrderCommand) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setId(UUID.randomUUID());
        orderEntity.setText(createOrderCommand.text());
        orderRepository.save(orderEntity);
        return new CreateOrderResponse(orderEntity.getId());
    }
}
