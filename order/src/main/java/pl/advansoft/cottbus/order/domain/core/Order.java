package pl.advansoft.cottbus.order.domain.core;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import pl.advansoft.cottbus.common.domain.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Builder
@Getter
public class Order {
    private OrderId id;
    private CustomerId customerId;
    private RestaurantId restaurantId;
    private Money price;
    private OrderStatus status;
    private Timestamp creationDate;
    private List<String> failureMessages;
    private OrderAddress deliveryAddress;
    private List<BasketItem> basket;

    public void initialize() {
        id = new OrderId(UUID.randomUUID());
        status = OrderStatus.PENDING;
        creationDate = new Timestamp(System.currentTimeMillis());
        initializeBasketItems();
    }

    private void initializeBasketItems() {
        int itemNumber = 1;
        for (BasketItem item : basket) {
            item.initializeBasketItem(id, itemNumber++);
        }
    }
}
