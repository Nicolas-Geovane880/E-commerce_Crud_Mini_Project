package E_Commerce.EcommerceTest.controller;

import E_Commerce.EcommerceTest.dto.OrderPostRequest;
import E_Commerce.EcommerceTest.dto.OrderResponse;
import E_Commerce.EcommerceTest.entity.Order;
import E_Commerce.EcommerceTest.mapper.OrderMapper;
import E_Commerce.EcommerceTest.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping (path = "orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderMapper orderMapper;

    @PostMapping
    public ResponseEntity<Order> save (@RequestBody OrderPostRequest request) {

        Order savedOrder = orderService.save(request);

        return ResponseEntity.ok(savedOrder);
    }
}
