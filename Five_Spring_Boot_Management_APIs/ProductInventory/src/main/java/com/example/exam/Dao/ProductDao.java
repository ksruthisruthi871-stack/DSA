package com.example.exam.Dao;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.example.exam.Model.ProductEntity;
import com.example.exam.Repository.ProductRepository;

@Repository
public class ProductDao {
    private final ProductRepository repository;
    public ProductDao(ProductRepository repository) { this.repository = repository; }
    public ProductEntity add(ProductEntity item) { return repository.save(item); }
    public List<ProductEntity> getAll() { return repository.findAll(); }
    public ProductEntity getId(Long id) { return repository.findById(id).orElse(null); }
    public void delete(Long id) { repository.deleteById(id); }
    public ProductEntity save(ProductEntity item) { return repository.save(item); }
    public List<ProductEntity> byCategory(String category) { return repository.findByCategoryIgnoreCase(category); }
public List<ProductEntity> lowStock(int quantity) { return repository.findByQuantityLessThan(quantity); }

}
