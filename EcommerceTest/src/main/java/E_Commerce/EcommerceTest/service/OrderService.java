package E_Commerce.EcommerceTest.service;

import E_Commerce.EcommerceTest.dto.OrderPostRequest;
import E_Commerce.EcommerceTest.dto.OrderProductPostRequest;
import E_Commerce.EcommerceTest.entity.Order;
import E_Commerce.EcommerceTest.entity.OrderProduct;
import E_Commerce.EcommerceTest.entity.Product;
import E_Commerce.EcommerceTest.entity.User;
import E_Commerce.EcommerceTest.factory.OrderFactory;
import E_Commerce.EcommerceTest.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private OrderFactory orderFactory;

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    public Order save (OrderPostRequest request) {
        User foundUser = userService.findById(request.userId());

        Map<Product, Integer> productsAndTheirQuantities = productService.getProductsAndTheirQuantities(request);

        Order order = orderFactory.newOrder(foundUser, productsAndTheirQuantities);

        return orderRepository.save(order);
    }

//    public Order findById (Long id) {
//
//    }
}
