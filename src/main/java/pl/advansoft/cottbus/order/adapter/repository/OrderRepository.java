package pl.advansoft.cottbus.order.adapter.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import pl.advansoft.cottbus.common.domain.OrderId;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;
import pl.advansoft.cottbus.order.domain.core.Order;
import pl.advansoft.cottbus.order.entity.OrderEntity;
import pl.advansoft.cottbus.order.entity.OrderEntityCommandMapper;
import pl.advansoft.cottbus.order.entity.OrderEntityQueryMapper;

import java.util.UUID;

@Repository
public class OrderRepository {

    private final OrderCrudRepository orderCrudRepository;
    private final OrderEntityCommandMapper orderEntityCommandMapper;
    private final OrderEntityQueryMapper orderEntityQueryMapper;

    OrderRepository(OrderCrudRepository orderCrudRepository,
                    OrderEntityCommandMapper orderEntityCommandMapper,
                    OrderEntityQueryMapper orderEntityQueryMapper) {
        this.orderCrudRepository = orderCrudRepository;
        this.orderEntityCommandMapper = orderEntityCommandMapper;
        this.orderEntityQueryMapper = orderEntityQueryMapper;
    }

    public OrderProjection getOrderProjection(UUID orderId) {
        return orderCrudRepository.findById(orderId)
                .map(orderEntityQueryMapper::orderEntityToOrderProjection)
                .orElse(OrderProjection.builder().build());
    }

    public void save(Order order) {
        OrderEntity orderEntity = orderEntityCommandMapper.orderToOrderEntity(order);
        orderCrudRepository.save(orderEntity);
    }
}

@Repository
interface OrderCrudRepository extends CrudRepository<OrderEntity, UUID> {
}
