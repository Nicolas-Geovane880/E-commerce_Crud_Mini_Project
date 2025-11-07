package E_Commerce.EcommerceTest.mapper;

import E_Commerce.EcommerceTest.dto.OrderPostRequest;
import E_Commerce.EcommerceTest.dto.OrderProductResponse;
import E_Commerce.EcommerceTest.dto.OrderResponse;
import E_Commerce.EcommerceTest.entity.Order;
import E_Commerce.EcommerceTest.entity.OrderProduct;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Mapper (componentModel = "spring")
public abstract class OrderMapper {

    @Autowired
    private OrderProductMapper orderProductMapper;

    public OrderResponse toResponse (Order order) {
        Map<Long, OrderProduct> items = order.getItems();

        List<OrderProductResponse> itemsResponse = items.values().stream()
                .map(orderProductMapper::toResponse)
                .toList();

        int itemQuantity = items.values().stream()
                .mapToInt(OrderProduct::getQuantity)
                .sum();

        return OrderResponse.builder()
                .userName(order.getUser().getName())
                .items(itemsResponse)
                .itemsQuantity(itemQuantity)
                .totalPrice(order.getTotalPrice())
                .build();
    }
}
