package pl.advansoft.cottbus.order.entity;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.bl.query.OrderAddressProjection;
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
                .deliveryAddress(addressEntityToDeliveryAddress(orderEntity.getDeliveryAddress()))
                .build();
    }

    private OrderAddressProjection addressEntityToDeliveryAddress(OrderAddressEntity deliveryAddress) {
        return OrderAddressProjection
                .builder()
                .id(deliveryAddress.getId())
                .street(deliveryAddress.getStreet())
                .postalCode(deliveryAddress.getPostCode())
                .city(deliveryAddress.getCity())
                .houseNo(deliveryAddress.getHouseNo())
                .build();
    }
}
