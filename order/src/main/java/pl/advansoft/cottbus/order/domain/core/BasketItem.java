package pl.advansoft.cottbus.order.domain.core;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import pl.advansoft.cottbus.common.domain.Money;
import pl.advansoft.cottbus.common.domain.OrderId;
import pl.advansoft.cottbus.common.domain.Quantity;

@AllArgsConstructor
@Builder
@Getter
public class BasketItem {

    private Integer itemNumber;

    private OrderId orderId;

    private Product product;

    private Quantity quantity;

    private Money totalPrice;

    void initializeBasketItem(OrderId orderId, Integer itemNumber) {
        this.orderId = orderId;
        this.itemNumber = itemNumber;
    }
}
