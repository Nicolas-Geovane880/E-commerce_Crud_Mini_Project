package E_Commerce.EcommerceTest.dto;

import lombok.Builder;

@Builder
public record OrderProductResponse
        (String productName,
         Double productPrice,
         Integer quantity) {
}
