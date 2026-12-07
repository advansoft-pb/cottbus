package pl.advansoft.cottbus.order.bl.command;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.common.domain.CustomerId;
import pl.advansoft.cottbus.common.domain.Money;
import pl.advansoft.cottbus.common.domain.RestaurantId;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.bl.command.dto.OrderAddressDto;
import pl.advansoft.cottbus.order.domain.core.Order;
import pl.advansoft.cottbus.order.domain.core.OrderAddress;

import java.util.UUID;

@Component
public class OrderCommandMapper {
    public Order createOrderCommandToOrder(CreateOrderCommand createOrderCommand) {
        return Order
                .builder()
                .customerId(new CustomerId(createOrderCommand.customerId()))
                .restaurantId(new RestaurantId(createOrderCommand.restaurantId()))
                .price(new Money(createOrderCommand.price()))
                .deliveryAddress(orderAddressDtoToOrderAddress(createOrderCommand.address()))
                .build();
    }

    private OrderAddress orderAddressDtoToOrderAddress(OrderAddressDto orderAddressDto) {
        return new OrderAddress(
                UUID.randomUUID(),
                orderAddressDto.street(),
                orderAddressDto.postalCode(),
                orderAddressDto.city(),
                orderAddressDto.houseNo()
        );
    }
}
