package pl.advansoft.cottbus.order.adapter.repository;

import org.springframework.stereotype.Repository;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;
import pl.advansoft.cottbus.order.domain.core.Order;
import pl.advansoft.cottbus.order.entity.OrderEntity;
import pl.advansoft.cottbus.order.entity.OrderEntityCommandMapper;
import pl.advansoft.cottbus.order.entity.OrderEntityQueryMapper;

import java.util.UUID;

@Repository
public class OrderEntityRepository {

    private final OrderEntityCrudRepository orderEntityCrudRepository;
    private final OrderEntityCommandMapper orderEntityCommandMapper;
    private final OrderEntityQueryMapper orderEntityQueryMapper;

    OrderEntityRepository(OrderEntityCrudRepository orderEntityCrudRepository,
                          OrderEntityCommandMapper orderEntityCommandMapper,
                          OrderEntityQueryMapper orderEntityQueryMapper) {
        this.orderEntityCrudRepository = orderEntityCrudRepository;
        this.orderEntityCommandMapper = orderEntityCommandMapper;
        this.orderEntityQueryMapper = orderEntityQueryMapper;
    }

    public OrderProjection getOrderProjection(UUID orderId) {
        return orderEntityCrudRepository.findById(orderId)
                .map(orderEntityQueryMapper::orderEntityToOrderProjection)
                .orElse(OrderProjection.builder().build());
    }

    public void save(Order order) {
        OrderEntity orderEntity = orderEntityCommandMapper.orderToOrderEntity(order);
        orderEntityCrudRepository.save(orderEntity);
    }
}
