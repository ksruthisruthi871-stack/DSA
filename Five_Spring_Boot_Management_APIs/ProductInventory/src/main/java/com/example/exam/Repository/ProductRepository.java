package com.example.exam.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.exam.Model.ProductEntity;
import java.math.BigDecimal;
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByCategoryIgnoreCase(String category);
List<ProductEntity> findByQuantityLessThan(int quantity);

}
