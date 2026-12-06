package hutech.j2ee.bai6.repository;

import hutech.j2ee.bai6.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
