package pl.advansoft.cottbus.order.bl.service;

import org.springframework.stereotype.Service;
import pl.advansoft.cottbus.order.adapter.repository.OrderRepository;
import pl.advansoft.cottbus.order.entity.OrderEntity;

import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public UUID create(OrderEntity orderEntity) {
        orderEntity.setId(UUID.randomUUID());
        orderRepository.save(orderEntity);
        return orderEntity.getId();
    }

    public OrderEntity get(UUID orderId) {
        return orderRepository.findById(orderId).orElse(new OrderEntity());
    }
}
