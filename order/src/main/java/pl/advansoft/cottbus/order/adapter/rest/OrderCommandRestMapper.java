package pl.advansoft.cottbus.order.adapter.rest;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderRequest;
import pl.advansoft.cottbus.order.bl.command.dto.BasketItemDto;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.bl.command.dto.OrderAddressDto;

import java.util.List;

@Component
public class OrderCommandRestMapper {

    public CreateOrderCommand createOrderRequestToCreateOrderCommand(CreateOrderRequest createOrderRequest) {
        return CreateOrderCommand
                .builder()
                .customerId(createOrderRequest.customerId())
                .restaurantId(createOrderRequest.restaurantId())
                .price(createOrderRequest.price())
                .address(orderAddressCreateRequestToOrderAddressDto(createOrderRequest.address()))
                .items(createBasketItemRequestToBasketItemsDto(createOrderRequest.items()))
                .build();
    }

    private OrderAddressDto orderAddressCreateRequestToOrderAddressDto(CreateOrderRequest.CreateOrderAddressRequest address) {
        return OrderAddressDto
                .builder()
                .street(address.street())
                .postalCode(address.postalCode())
                .city(address.city())
                .houseNo(address.houseNo())
                .build();
    }

    private List<BasketItemDto> createBasketItemRequestToBasketItemsDto(List<CreateOrderRequest.CreateBasketItemRequest> items) {
        return items
                .stream()
                .map(request -> BasketItemDto
                        .builder()
                        .productId(request.productId())
                        .quantity(request.quantity())
                        .price(request.price())
                        .totalPrice(request.totalPrice())
                        .build()
                )
                .toList();
    }
}
