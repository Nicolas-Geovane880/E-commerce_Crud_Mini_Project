package E_Commerce.EcommerceTest.repository;

import E_Commerce.EcommerceTest.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
