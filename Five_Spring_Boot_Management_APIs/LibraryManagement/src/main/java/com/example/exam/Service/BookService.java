package com.example.exam.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.exam.Dao.BookDao;
import com.example.exam.Model.BookEntity;

@Service
public class BookService {
    private final BookDao dao;
    public BookService(BookDao dao) { this.dao = dao; }
    private BookEntity require(Long id) {
        BookEntity item = dao.getId(id);
        if (item == null) throw new java.util.NoSuchElementException("BookEntity not found with id: " + id);
        return item;
    }
    public BookEntity add(BookEntity item) {

        return dao.add(item);
    }
    public List<BookEntity> getAll() { return dao.getAll(); }
    public BookEntity getById(Long id) { return require(id); }
    public BookEntity update(Long id, BookEntity item) {
        BookEntity old = require(id);

        item.setBookId(id);
        return dao.save(item);
    }
    public void delete(Long id) { require(id); dao.delete(id); }
    public List<BookEntity> byAuthor(String a) { return dao.byAuthor(a); }
public List<BookEntity> byCategory(String c) { return dao.byCategory(c); }
public List<BookEntity> available() { return dao.available(0); }
public BookEntity changeCopies(Long id, int change) {
    BookEntity b = require(id);
    int updated = b.getAvailableCopies() + change;
    if (updated < 0) throw new IllegalArgumentException("Available copies cannot be negative");
    b.setAvailableCopies(updated); return dao.save(b);
}

}
