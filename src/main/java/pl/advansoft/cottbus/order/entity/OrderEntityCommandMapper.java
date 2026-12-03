package pl.advansoft.cottbus.order.entity;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.domain.core.Order;

@Component
public class OrderEntityCommandMapper {

    public OrderEntity orderToOrderEntity(Order order) {
        return OrderEntity
                .builder()
                .id(order.getId().id())
                .text(order.getText())
                .status(order.getStatus())
                .creationDate(order.getCreationDate())
                .build();
    }
}
