package com.example.exam.Model;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
@Entity
@Table(name = "products")
@Data
public class ProductEntity {
    @Id\n    @GeneratedValue(strategy = GenerationType.IDENTITY)\n    private Long productId;\n    private String productName;\n    private String category;\n    private BigDecimal price;\n    private int quantity;\n    private String brand;\n    private String description;\n
}
