package E_Commerce.EcommerceTest.service;

import E_Commerce.EcommerceTest.entity.OrderProduct;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PricingService {

    public double calculateTotalPriceAndCheckDiscount (List<OrderProduct> items) {
        double sum = items.stream().mapToDouble(o -> o.getProduct().getPrice()).sum();

        if (sum > 5_000) return sum * 0.9;

        return sum;
    }

}
