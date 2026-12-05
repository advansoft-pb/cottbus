package pl.advansoft.cottbus.order.bl.query;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.cottbus.order.adapter.repository.OrderEntityRepository;

import java.util.UUID;

@Component
public class GetOrderQueryHandler {

    private final OrderEntityRepository orderEntityRepository;

    public GetOrderQueryHandler(OrderEntityRepository orderEntityRepository) {
        this.orderEntityRepository = orderEntityRepository;
    }

    @Transactional(readOnly = true)
    public OrderProjection getOrderById(UUID orderId) {
        return orderEntityRepository.getOrderProjection(orderId);
    }
}
