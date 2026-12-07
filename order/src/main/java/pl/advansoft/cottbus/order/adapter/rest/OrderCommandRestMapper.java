package pl.advansoft.cottbus.order.adapter.rest;

import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderRequest;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.bl.command.dto.OrderAddressDto;

@Component
public class OrderCommandRestMapper {

    public CreateOrderCommand createOrderRequestToCreateOrderCommand(CreateOrderRequest createOrderRequest) {
        return CreateOrderCommand
                .builder()
                .customerId(createOrderRequest.customerId())
                .restaurantId(createOrderRequest.restaurantId())
                .price(createOrderRequest.price())
                .address(orderAddressCreateRequestToOrderAddressDto(createOrderRequest.address()))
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
}
