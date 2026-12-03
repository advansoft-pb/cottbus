package pl.advansoft.cottbus.order.adapter.rest;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderRequest;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;

@Component
public class OrderCommandRestMapper {

    public CreateOrderCommand createOrderRequestToCreateOrderCommand(CreateOrderRequest createOrderRequest) {
        return CreateOrderCommand
                .builder()
                .customerId(createOrderRequest.customerId())
                .restaurantId(createOrderRequest.restaurantId())
                .price(createOrderRequest.price())
                .text(createOrderRequest.text())
                .build();
    }
}
