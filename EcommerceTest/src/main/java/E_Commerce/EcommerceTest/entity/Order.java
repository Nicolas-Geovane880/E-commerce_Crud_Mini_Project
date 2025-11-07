package E_Commerce.EcommerceTest.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @OneToMany (mappedBy = "order", cascade = CascadeType.ALL)
    @JsonManagedReference
    private Map<Long, OrderProduct> items = new HashMap<>();

    private Double totalPrice = 0D;

    private Integer itemsQuantity = 0;

    public void addItem (Product product, int quantity) {
        OrderProduct existing = items.get(product.getId());

        if (existing != null) {
            existing.increaseQuantity(quantity);
        }
        else {
            OrderProduct orderProduct = OrderProduct.builder()
                    .order(this)
                    .product(product)
                    .quantity(quantity)
                    .build();

            items.put(product.getId(), orderProduct);
            this.increaseQuantity(quantity);

            product.decreaseStock(quantity);
        }
    }

    public void calculateTotalPrice () {
        this.totalPrice = checkDiscount(items.values().stream()
                .mapToDouble(o -> o.getProduct().getPrice() * o.getQuantity())
                .sum());
    }

    private double checkDiscount (double totalPrice) {
        if (totalPrice > 5_000) return totalPrice * 0.9;

        return totalPrice;
    }

    private void increaseQuantity (int quantity) {
        this.itemsQuantity += quantity;
    }
}
