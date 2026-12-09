package com.example.exam.Controller;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import com.example.exam.Model.BookEntity;
import com.example.exam.Service.BookService;
@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService service;
    public BookController(BookService service) { this.service = service; }
    @PostMapping public BookEntity add(@RequestBody BookEntity item) { return service.add(item); }
    @GetMapping public List<BookEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public BookEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PutMapping("/{id}") public BookEntity update(@PathVariable Long id, @RequestBody BookEntity item) { return service.update(id, item); }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) { service.delete(id); return "BookEntity deleted successfully"; }
    @GetMapping("/author/{author}") public List<BookEntity> byAuthor(@PathVariable String author) { return service.byAuthor(author); }
@GetMapping("/category/{category}") public List<BookEntity> byCategory(@PathVariable String category) { return service.byCategory(category); }
@GetMapping("/available") public List<BookEntity> available() { return service.available(); }
@PutMapping("/{id}/copies") public BookEntity changeCopies(@PathVariable Long id, @RequestParam int change) { return service.changeCopies(id, change); }

}
