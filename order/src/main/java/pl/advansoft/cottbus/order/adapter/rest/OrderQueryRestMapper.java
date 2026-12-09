package pl.advansoft.cottbus.order.adapter.rest;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.adapter.rest.dto.GetOrderDetailsResponse;
import pl.advansoft.cottbus.order.bl.query.BasketItemProjection;
import pl.advansoft.cottbus.order.bl.query.OrderAddressProjection;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;

import java.util.Collections;
import java.util.List;

@Component
public class OrderQueryRestMapper {

    public GetOrderDetailsResponse orderProjectionToGetOrderDetailsResponse(OrderProjection orderProjection) {
        return GetOrderDetailsResponse
                .builder()
                .orderId(orderProjection.id())
                .customerId(orderProjection.customerId())
                .restaurantId(orderProjection.restaurantId())
                .price(orderProjection.price())
                .status(orderProjection.status())
                .failureMessages(orderProjection.failureMessages())
                .address(addressToOrderAddressDto(orderProjection.deliveryAddress()))
                .items(basketItemToBasketItemDto(orderProjection.basket()))
                .build();
    }

    private GetOrderDetailsResponse.OrderAddressDto addressToOrderAddressDto(OrderAddressProjection orderAddressProjection) {

        if (orderAddressProjection == null) {
            return GetOrderDetailsResponse.OrderAddressDto.builder().build();
        }

        return GetOrderDetailsResponse.OrderAddressDto
                .builder()
                .id(orderAddressProjection.id())
                .street(orderAddressProjection.street())
                .postalCode(orderAddressProjection.postalCode())
                .city(orderAddressProjection.city())
                .houseNo(orderAddressProjection.houseNo())
                .build();
    }

    private List<GetOrderDetailsResponse.BasketItemDto> basketItemToBasketItemDto(List<BasketItemProjection> basket) {

        if (basket == null) {
            return Collections.emptyList();
        }

        return basket
                .stream()
                .map(item -> GetOrderDetailsResponse.BasketItemDto
                        .builder()
                        .itemNumber(item.itemNumber())
                        .productId(item.productId())
                        .quantity(item.quantity())
                        .price(item.price())
                        .totalPrice(item.totalPrice())
                        .build()
                )
                .toList();
    }
}
