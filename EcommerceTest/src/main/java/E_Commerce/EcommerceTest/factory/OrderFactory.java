package E_Commerce.EcommerceTest.factory;

import E_Commerce.EcommerceTest.dto.OrderPostRequest;
import E_Commerce.EcommerceTest.entity.Order;
import E_Commerce.EcommerceTest.entity.Product;
import E_Commerce.EcommerceTest.entity.User;
import E_Commerce.EcommerceTest.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;


@Component
public class OrderFactory {

    @Autowired
    private OrderMapper orderMapper;

    public Order newOrder (User user, Map<Product, Integer> productsAndTheirQuantities) {
        Order order = new Order();

        order.setUser(user);

        for (Map.Entry<Product, Integer> map : productsAndTheirQuantities.entrySet()) {
            Product product = map.getKey();
            Integer quantity = map.getValue();

            order.addItem(product, quantity);
        }

        order.calculateTotalPrice();

        return order;
    }

}
