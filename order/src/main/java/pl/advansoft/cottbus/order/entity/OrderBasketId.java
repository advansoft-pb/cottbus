package pl.advansoft.cottbus.order.entity;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
public class OrderBasketId {

    private Integer itemNumber;

    private OrderEntity order;

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        OrderBasketId that = (OrderBasketId) o;

        return itemNumber.equals(that.itemNumber) && order.getId().equals(that.order.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemNumber, order.getId());
    }
}
