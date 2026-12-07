package pl.advansoft.cottbus.order.entity;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.domain.core.BasketItem;
import pl.advansoft.cottbus.order.domain.core.Order;
import pl.advansoft.cottbus.order.domain.core.OrderAddress;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class OrderEntityCommandMapper {

    public OrderEntity orderToOrderEntity(Order order) {
        OrderEntity orderEntity = OrderEntity
                .builder()
                .id(order.getId().id())
                .customerId(order.getCustomerId().id())
                .restaurantId(order.getRestaurantId().id())
                .price(order.getPrice().amount())
                .status(order.getStatus())
                .creationDate(order.getCreationDate())
                .failureMessages(order.getFailureMessages() == null ? null :
                        String.join(OrderEntity.FAILURE_MESSAGE_DELIMITER, order.getFailureMessages()))
                .deliveryAddress(orderAddressToAddressEntity(order.getDeliveryAddress()))
                .basket(basketItemToOrderBasket(order.getBasket()))
                .build();
        orderEntity.setThisToOrderAddressEntity();
        orderEntity.setThisToOrderBaskets();
        return orderEntity;
    }

    private OrderAddressEntity orderAddressToAddressEntity(OrderAddress deliveryAddress) {
        return OrderAddressEntity
                .builder()
                .id(deliveryAddress.getId())
                .street(deliveryAddress.getStreet())
                .postCode(deliveryAddress.getPostCode())
                .city(deliveryAddress.getCity())
                .houseNo(deliveryAddress.getHouseNo())
                .build();
    }

    private Set<OrderBasket> basketItemToOrderBasket(List<BasketItem> items) {
        return items
                .stream()
                .map(basketItem -> OrderBasket
                        .builder()
                        .itemNumber(basketItem.getItemNumber())
                        .productId(basketItem.getProduct().getId().id())
                        .totalPrice(basketItem.getTotalPrice().amount())
                        .quantity(basketItem.getQuantity().numberOfElements())
                        .price(basketItem.getProduct().getPrice().amount())
                        .totalPrice(basketItem.getTotalPrice().amount())
                        .build()
                )
                .collect(Collectors.toSet());
    }
}
