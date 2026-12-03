package pl.advansoft.cottbus.order.adapter.rest;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.order.adapter.rest.dto.GetOrderDetailsResponse;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;

@Component
public class OrderQueryRestMapper {

    public GetOrderDetailsResponse orderProjectionToGetOrderDetailsResponse(OrderProjection orderProjection) {
        return GetOrderDetailsResponse
                .builder()
                .id(orderProjection.id())
                .text(orderProjection.text())
                .status(orderProjection.status())
                .build();
    }
}
