package com.example.exam.Model;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
@Entity
@Table(name = "books")
@Data
public class BookEntity {
    @Id\n    @GeneratedValue(strategy = GenerationType.IDENTITY)\n    private Long bookId;\n    private String bookName;\n    private String author;\n    private String publisher;\n    private String category;\n    private BigDecimal price;\n    private int availableCopies;\n
}
