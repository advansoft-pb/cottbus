package pl.advansoft.cottbus.order.bl.query;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.cottbus.order.adapter.repository.OrderRepository;
import pl.advansoft.cottbus.order.entity.OrderEntity;

import java.util.UUID;

@Component
public class GetOrderQueryHandler {

    private final OrderRepository orderRepository;

    public GetOrderQueryHandler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public OrderProjection getOrderById(UUID orderId) {
        OrderEntity orderEntity = orderRepository.findById(orderId).orElse(OrderEntity.builder().build());
        return OrderProjection
                .builder()
                .id(orderEntity.getId())
                .text(orderEntity.getText())
                .build();
    }
}
