package pl.advansoft.cottbus.order.bl.command;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.common.domain.CustomerId;
import pl.advansoft.cottbus.common.domain.Money;
import pl.advansoft.cottbus.common.domain.RestaurantId;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.domain.core.Order;

@Component
public class OrderCommandMapper {
    public Order createOrderCommandToOrder(CreateOrderCommand createOrderCommand) {
        return Order
                .builder()
                .customerId(new CustomerId(createOrderCommand.customerId()))
                .restaurantId(new RestaurantId(createOrderCommand.restaurantId()))
                .price(new Money(createOrderCommand.price()))
                .text(createOrderCommand.text())
                .build();
    }
}
