package pl.advansoft.cottbus.order.entity;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;

import java.util.ArrayList;
import java.util.Arrays;

@Component
public class OrderEntityQueryMapper {
    public OrderProjection orderEntityToOrderProjection(OrderEntity orderEntity) {
        return OrderProjection
                .builder()
                .id(orderEntity.getId())
                .customerId(orderEntity.getCustomerId())
                .restaurantId(orderEntity.getRestaurantId())
                .price(orderEntity.getPrice())
                .status(orderEntity.getStatus())
                .creationDate(orderEntity.getCreationDate())
                .failureMessages(orderEntity.getFailureMessages() == null || orderEntity.getFailureMessages().isEmpty() ? null :
                        new ArrayList<>(Arrays.asList(orderEntity.getFailureMessages().split(OrderEntity.FAILURE_MESSAGE_DELIMITER))))
                .text(orderEntity.getText())
                .build();
    }
}
