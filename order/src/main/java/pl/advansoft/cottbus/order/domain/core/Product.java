package pl.advansoft.cottbus.order.domain.core;

import lombok.AllArgsConstructor;
import lombok.Getter;
import pl.advansoft.cottbus.common.domain.Money;
import pl.advansoft.cottbus.common.domain.ProductId;

@AllArgsConstructor
@Getter
public class Product {
    private ProductId id;
    private Money price;
}
