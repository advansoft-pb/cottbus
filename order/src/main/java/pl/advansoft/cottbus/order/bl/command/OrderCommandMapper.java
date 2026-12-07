package pl.advansoft.cottbus.order.bl.command;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.common.domain.*;
import pl.advansoft.cottbus.order.bl.command.dto.BasketItemDto;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.bl.command.dto.OrderAddressDto;
import pl.advansoft.cottbus.order.domain.core.BasketItem;
import pl.advansoft.cottbus.order.domain.core.Order;
import pl.advansoft.cottbus.order.domain.core.OrderAddress;
import pl.advansoft.cottbus.order.domain.core.Product;

import java.util.List;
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
                .basket(basketItemDtoToBasketItem(createOrderCommand.items()))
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

    private List<BasketItem> basketItemDtoToBasketItem(List<BasketItemDto> items) {
        return items
                .stream()
                .map(dto -> BasketItem
                        .builder()
                        .product(new Product(new ProductId(dto.productId()), new Money(dto.price())))
                        .quantity(new Quantity(dto.quantity()))
                        .totalPrice(new Money(dto.totalPrice()))
                        .build()
                )
                .toList();
    }
}
