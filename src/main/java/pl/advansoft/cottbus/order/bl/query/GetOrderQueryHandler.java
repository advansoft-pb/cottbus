package pl.advansoft.cottbus.order.bl.query;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.cottbus.order.adapter.repository.OrderRepository;

import java.util.UUID;

@Component
public class GetOrderQueryHandler {

    private final OrderRepository orderRepository;

    public GetOrderQueryHandler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public OrderProjection getOrderById(UUID orderId) {
        return orderRepository.getOrderProjection(orderId);
    }
}
