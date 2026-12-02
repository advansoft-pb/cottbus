package pl.advansoft.cottbus.order.bl;

import org.springframework.stereotype.Service;
import pl.advansoft.cottbus.order.adapter.repository.OrderRepository;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderRequest;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderResponse;
import pl.advansoft.cottbus.order.adapter.rest.dto.GetOrderDetailsResponse;
import pl.advansoft.cottbus.order.entity.OrderEntity;

import java.util.UUID;

@Service
public class OrderBusinessLogicService {

    private final OrderRepository orderRepository;

    public OrderBusinessLogicService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public CreateOrderResponse create(CreateOrderRequest createOrderRequest) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setId(UUID.randomUUID());
        orderEntity.setText(createOrderRequest.text());
        orderRepository.save(orderEntity);
        return new CreateOrderResponse(orderEntity.getId());
    }

    public GetOrderDetailsResponse get(UUID orderId) {
        OrderEntity orderEntity = orderRepository.findById(orderId).orElse(new OrderEntity());
        return new GetOrderDetailsResponse(orderEntity.getId(), orderEntity.getText());
    }
}
