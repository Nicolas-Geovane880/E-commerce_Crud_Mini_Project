package E_Commerce.EcommerceTest.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Product {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int stock;

    @Enumerated (EnumType.STRING)
    private Category category;

    private Double price;

    private boolean hasStock(int quantity) {
        if (quantity > stock) return false;

        return true;
    }

    public void decreaseStock (int quantity) {
        if (hasStock(quantity)) {
            this.stock -= quantity;
        }
        else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient stock");
        }
    }
}
