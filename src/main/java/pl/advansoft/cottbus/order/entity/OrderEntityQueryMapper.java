package pl.advansoft.cottbus.order.entity;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;

@Component
public class OrderEntityQueryMapper {
    public OrderProjection orderEntityToOrderProjection(OrderEntity orderEntity) {
        return OrderProjection
                .builder()
                .id(orderEntity.getId())
                .text(orderEntity.getText())
                .status(orderEntity.getStatus())
                .creationDate(orderEntity.getCreationDate())
                .build();
    }
}
