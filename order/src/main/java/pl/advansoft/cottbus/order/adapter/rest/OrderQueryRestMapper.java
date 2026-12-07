package pl.advansoft.cottbus.order.adapter.rest;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.adapter.rest.dto.GetOrderDetailsResponse;
import pl.advansoft.cottbus.order.bl.query.OrderAddressProjection;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;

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
                .build();
    }

    private GetOrderDetailsResponse.OrderAddressDto addressToOrderAddressDto(OrderAddressProjection orderAddressProjection) {
        return GetOrderDetailsResponse.OrderAddressDto
                .builder()
                .id(orderAddressProjection.id())
                .street(orderAddressProjection.street())
                .postalCode(orderAddressProjection.postalCode())
                .city(orderAddressProjection.city())
                .houseNo(orderAddressProjection.houseNo())
                .build();
    }
}
