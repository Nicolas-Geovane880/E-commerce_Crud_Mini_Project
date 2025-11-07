package E_Commerce.EcommerceTest.mapper;

import E_Commerce.EcommerceTest.dto.OrderProductResponse;
import E_Commerce.EcommerceTest.entity.OrderProduct;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring")
public abstract class OrderProductMapper {

    public OrderProductResponse toResponse (OrderProduct orderProduct) {
        return OrderProductResponse.builder()
                .productName(orderProduct.getProduct().getName())
                .productPrice(orderProduct.getProduct().getPrice())
                .quantity(orderProduct.getQuantity())
                .build();
    }

}
