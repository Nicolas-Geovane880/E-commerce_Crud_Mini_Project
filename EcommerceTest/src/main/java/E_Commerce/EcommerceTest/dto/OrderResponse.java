package E_Commerce.EcommerceTest.dto;

import lombok.Builder;
import java.util.List;

@Builder
public record OrderResponse
        (String userName,
         List<OrderProductResponse> items,
         Double totalPrice,
         Integer itemsQuantity) {
}
