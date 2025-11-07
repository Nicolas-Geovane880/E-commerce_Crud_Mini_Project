package E_Commerce.EcommerceTest.dto;

import java.util.List;

public record OrderPostRequest
        (Long userId,
         List<OrderProductPostRequest> items) {}


