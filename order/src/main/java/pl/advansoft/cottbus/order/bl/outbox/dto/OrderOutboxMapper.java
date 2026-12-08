package pl.advansoft.cottbus.order.bl.outbox.dto;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.common.bl.outbox.model.OutboxStatus;
import pl.advansoft.cottbus.order.bl.saga.SagaStatusMapper;
import pl.advansoft.cottbus.order.domain.core.BasketItem;
import pl.advansoft.cottbus.order.domain.core.Order;
import pl.advansoft.cottbus.order.domain.core.OrderAddress;
import pl.advansoft.cottbus.order.domain.event.OrderCreatedEvent;

import java.util.List;
import java.util.UUID;

@Component
public class OrderOutboxMapper {

    private final SagaStatusMapper sagaStatusMapper;

    public OrderOutboxMapper(SagaStatusMapper sagaStatusMapper) {
        this.sagaStatusMapper = sagaStatusMapper;
    }

    public OrderCreatedOutboxMessage orderCreatedEventToOrderCreatedOutboxMessage(OrderCreatedEvent orderCreatedEvent) {

        Order order = orderCreatedEvent.getOrder();
        OrderCreatedOutboxMessage orderCreatedOutboxMessage = new OrderCreatedOutboxMessage();
        orderCreatedOutboxMessage.setId(UUID.randomUUID());
        orderCreatedOutboxMessage.setCreatedDate(orderCreatedEvent.getCreatedAt());
        orderCreatedOutboxMessage.setAggregateId(order.getId().id());
        orderCreatedOutboxMessage.setAggregateName(order.getClass().getSimpleName());
        orderCreatedOutboxMessage.setSagaId(UUID.randomUUID());
        orderCreatedOutboxMessage.setOutboxStatus(OutboxStatus.STARTED);
        orderCreatedOutboxMessage.setPayload(orderToOrderEventPayload(order));
        orderCreatedOutboxMessage.setSagaStatus(sagaStatusMapper.orderStatusToSagaStatus(order.getStatus()));

        return orderCreatedOutboxMessage;
    }

    private static OrderEventPayload orderToOrderEventPayload(Order order) {
        return OrderEventPayload.builder()
                .orderId(order.getId().id().toString())
                .customerId(order.getCustomerId().id().toString())
                .restaurantId(order.getRestaurantId().id().toString())
                .creationDate(order.getCreationDate())
                .price(order.getPrice().amount())
                .status(order.getStatus().name())
                .basket(orderBasketItemsToBasketItemPayload(order.getBasket()))
                .deliveryAddress(orderAddressToOrderAddressPayload(order.getDeliveryAddress()))
                .build();
    }

    private static List<BasketItemPayload> orderBasketItemsToBasketItemPayload(List<BasketItem> basketItems) {
        return basketItems.stream().map(basketItem -> BasketItemPayload.builder()
                .itemNumber(basketItem.getItemNumber())
                .productId(basketItem.getProduct().getId().id().toString())
                .price(basketItem.getProduct().getPrice().amount())
                .quantity(basketItem.getQuantity().numberOfElements())
                .totalPrice(basketItem.getTotalPrice().amount())
                .build()).toList();
    }

    private static OrderAddressPayload orderAddressToOrderAddressPayload(OrderAddress address) {
        return OrderAddressPayload.builder()
                .orderAddressId(address.getId().toString())
                .street(address.getStreet())
                .postCode(address.getPostCode())
                .city(address.getCity())
                .houseNo(address.getHouseNo())
                .build();
    }
}
