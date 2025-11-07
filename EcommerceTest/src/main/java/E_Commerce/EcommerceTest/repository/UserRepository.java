package E_Commerce.EcommerceTest.repository;

import E_Commerce.EcommerceTest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
