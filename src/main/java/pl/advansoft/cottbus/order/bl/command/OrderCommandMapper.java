package pl.advansoft.cottbus.order.bl.command;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.domain.core.Order;

@Component
public class OrderCommandMapper {
    public Order createOrderCommandToOrder(CreateOrderCommand createOrderCommand) {
        return Order
                .builder()
                .text(createOrderCommand.text())
                .build();
    }
}
