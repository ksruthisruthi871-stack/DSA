package com.example.exam.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.exam.Model.BookEntity;
import java.math.BigDecimal;
public interface BookRepository extends JpaRepository<BookEntity, Long> {
    List<BookEntity> findByAuthorContainingIgnoreCase(String author);
List<BookEntity> findByCategoryIgnoreCase(String category);
List<BookEntity> findByAvailableCopiesGreaterThan(int copies);

}
