package pl.advansoft.cottbus.order.adapter.rest;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderRequest;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderResponse;
import pl.advansoft.cottbus.order.adapter.rest.dto.GetOrderDetailsResponse;
import pl.advansoft.cottbus.order.bl.service.OrderService;
import pl.advansoft.cottbus.order.entity.OrderEntity;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<GetOrderDetailsResponse> getOrderDetails(@PathVariable UUID orderId) {
        GetOrderDetailsResponse getOrderDetailsResponse = orderService.get(orderId);
        return ResponseEntity.ok(getOrderDetailsResponse);
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponse> createOrder(@RequestBody @Valid CreateOrderRequest createOrderRequest) {
        return ResponseEntity.ok(orderService.create(createOrderRequest));
    }
}
