package pl.advansoft.cottbus.order.entity;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.domain.core.Order;

@Component
public class OrderEntityCommandMapper {

    public OrderEntity orderToOrderEntity(Order order) {
        return OrderEntity
                .builder()
                .id(order.getId().id())
                .customerId(order.getCustomerId().id())
                .restaurantId(order.getRestaurantId().id())
                .price(order.getPrice().amount())
                .status(order.getStatus())
                .creationDate(order.getCreationDate())
                .failureMessages(order.getFailureMessages() == null ? null :
                        String.join(OrderEntity.FAILURE_MESSAGE_DELIMITER, order.getFailureMessages()))
                .text(order.getText())
                .build();
    }
}
