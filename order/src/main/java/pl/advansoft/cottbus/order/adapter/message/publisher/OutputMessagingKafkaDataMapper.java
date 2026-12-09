package pl.advansoft.cottbus.order.adapter.message.publisher;

import pl.advansoft.cottbus.order.bl.outbox.dto.*;
import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.kafka.model.BasketItemMessageDto;
import pl.advansoft.cottbus.order.kafka.model.OrderAddressMessageDto;
import pl.advansoft.cottbus.order.kafka.model.OrderMessageDto;
import pl.advansoft.cottbus.order.kafka.model.event.OrderCreatedEventDtoKafka;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;

@Component
public class OutputMessagingKafkaDataMapper {

    public OrderCreatedEventDtoKafka orderCreatedOutboxMessageToOrderCreatedEventDtoKafka(OrderCreatedOutboxMessage outboxMessage) {

        Object payload = outboxMessage.getPayload();
        OrderMessageDto orderMessageDto = null;

        if (payload instanceof HashMap<?, ?> messagePayload) {

            orderMessageDto = OrderMessageDto.builder()
                    .orderId((String) messagePayload.get("orderId"))
                    .customerId((String) messagePayload.get("customerId"))
                    .restaurantId((String) messagePayload.get("restaurantId"))
//                  .price((Double) messagePayload.get("price"))
                    .status((String) messagePayload.get("status"))
//                  .creationDate((Double) messagePayload.get("creationDate"))
//                  .deliveryAddress(orderAddressPayloadToOrderAddressDto((OrderAddressPayload) messagePayload.get("deliveryAddress")))
//                  .basket(basketItemPayloadToBasketItemDto((List<BasketItemPayload>) messagePayload.get("basket")))
                    .build();
        }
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
