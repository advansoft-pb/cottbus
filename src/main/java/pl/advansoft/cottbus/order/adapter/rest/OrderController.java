package pl.advansoft.cottbus.order.adapter.rest;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderRequest;
import pl.advansoft.cottbus.order.adapter.rest.dto.CreateOrderResponse;
import pl.advansoft.cottbus.order.adapter.rest.dto.GetOrderDetailsResponse;
import pl.advansoft.cottbus.order.bl.OrderBusinessLogicService;
import pl.advansoft.cottbus.order.bl.command.dto.CreateOrderCommand;
import pl.advansoft.cottbus.order.bl.query.OrderProjection;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
class OrderController {

    private final OrderBusinessLogicService orderBusinessLogicService;
    private final OrderCommandRestMapper orderCommandRestMapper;
    private final OrderQueryRestMapper orderQueryRestMapper;

    public OrderController(final OrderBusinessLogicService orderBusinessLogicService,
                           final OrderCommandRestMapper orderCommandRestMapper,
                           final OrderQueryRestMapper orderQueryRestMapper) {
        this.orderBusinessLogicService = orderBusinessLogicService;
        this.orderCommandRestMapper = orderCommandRestMapper;
        this.orderQueryRestMapper = orderQueryRestMapper;
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<GetOrderDetailsResponse> getOrderDetails(@PathVariable UUID orderId) {
        OrderProjection orderProjection = orderBusinessLogicService.get(orderId);
        GetOrderDetailsResponse getOrderDetailsResponse = orderQueryRestMapper.orderProjectionToGetOrderDetailsResponse(orderProjection);
        return ResponseEntity.ok(getOrderDetailsResponse);
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponse> createOrder(@RequestBody @Valid CreateOrderRequest createOrderRequest) {
        CreateOrderCommand createOrderCommand = orderCommandRestMapper.createOrderRequestToCreateOrderCommand(createOrderRequest);
        CreateOrderResponse createOrderResponse = new CreateOrderResponse(orderBusinessLogicService.create(createOrderCommand).id());
        return ResponseEntity.ok(createOrderResponse);
    }
}
