package com.example.exam.Dao;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.example.exam.Model.BookEntity;
import com.example.exam.Repository.BookRepository;

@Repository
public class BookDao {
    private final BookRepository repository;
    public BookDao(BookRepository repository) { this.repository = repository; }
    public BookEntity add(BookEntity item) { return repository.save(item); }
    public List<BookEntity> getAll() { return repository.findAll(); }
    public BookEntity getId(Long id) { return repository.findById(id).orElse(null); }
    public void delete(Long id) { repository.deleteById(id); }
    public BookEntity save(BookEntity item) { return repository.save(item); }
    public List<BookEntity> byAuthor(String author) { return repository.findByAuthorContainingIgnoreCase(author); }
public List<BookEntity> byCategory(String category) { return repository.findByCategoryIgnoreCase(category); }
public List<BookEntity> available(int copies) { return repository.findByAvailableCopiesGreaterThan(copies); }

}
