package pl.advansoft.cottbus.order.adapter.rest;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderRequest;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderResponse;
import pl.advansoft.cottbus.order.adapter.rest.dto.GetOrderDetailsResponse;
import pl.advansoft.cottbus.order.bl.OrderBusinessLogicService;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
class OrderController {

    private final OrderBusinessLogicService orderBusinessLogicService;
    private final OrderCommandRestMapper orderCommandRestMapper;

    public OrderController(OrderBusinessLogicService orderBusinessLogicService,
                           OrderCommandRestMapper orderCommandRestMapper) {
        this.orderBusinessLogicService = orderBusinessLogicService;
        this.orderCommandRestMapper = orderCommandRestMapper;
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<GetOrderDetailsResponse> getOrderDetails(@PathVariable UUID orderId) {
        GetOrderDetailsResponse getOrderDetailsResponse = orderBusinessLogicService.get(orderId);
        return ResponseEntity.ok(getOrderDetailsResponse);
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponse> createOrder(@RequestBody @Valid CreateOrderRequest createOrderRequest) {
        CreateOrderCommand createOrderCommand = orderCommandRestMapper.createOrderRequestToCreateOrderCommand(createOrderRequest);
        return ResponseEntity.ok(orderBusinessLogicService.create(createOrderCommand));
    }
}
