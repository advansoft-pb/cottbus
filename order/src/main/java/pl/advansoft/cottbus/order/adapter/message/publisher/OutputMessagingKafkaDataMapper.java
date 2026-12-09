package pl.advansoft.cottbus.order.adapter.message.publisher;

import pl.advansoft.cottbus.order.bl.outbox.dto.*;
import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.kafka.model.BasketItemMessageDto;
import pl.advansoft.cottbus.order.kafka.model.OrderAddressMessageDto;
import pl.advansoft.cottbus.order.kafka.model.OrderMessageDto;
import pl.advansoft.cottbus.order.kafka.model.event.OrderCreatedEventDtoKafka;

import java.util.List;

@Component
public class OutputMessagingKafkaDataMapper {

    public OrderCreatedEventDtoKafka orderCreatedOutboxMessageToOrderCreatedEventDtoKafka(OrderCreatedOutboxMessage outboxMessage) {
        OrderEventPayload messagePayload = (OrderEventPayload) outboxMessage.getPayload();

        OrderMessageDto orderMessageDto = OrderMessageDto
                .builder()
                .orderId(messagePayload.orderId())
                .customerId(messagePayload.customerId())
                .restaurantId(messagePayload.restaurantId())
                .price(messagePayload.price())
                .status(messagePayload.status())
                .creationDate(messagePayload.creationDate())
                .deliveryAddress(orderAddressPayloadToOrderAddressDto(messagePayload.deliveryAddress()))
                .basket(basketItemPayloadToBasketItemDto(messagePayload.basket()))
                .build();

        return new OrderCreatedEventDtoKafka(orderMessageDto, orderMessageDto.orderId(), outboxMessage.getCreatedDate(), outboxMessage.getSagaId().toString());
    }

    private static OrderAddressMessageDto orderAddressPayloadToOrderAddressDto(OrderAddressPayload orderAddressPayload) {
        return new OrderAddressMessageDto(orderAddressPayload.orderAddressId(), orderAddressPayload.street(), orderAddressPayload.postCode(),
                orderAddressPayload.city(), orderAddressPayload.houseNo());
    }

    private static List<BasketItemMessageDto> basketItemPayloadToBasketItemDto(List<BasketItemPayload> basketItemPayloads) {
        return basketItemPayloads.stream()
                .map(payload -> new BasketItemMessageDto(payload.itemNumber(), payload.productId(), payload.price(),
                        payload.quantity(), payload.totalPrice())).toList();
    }
}
