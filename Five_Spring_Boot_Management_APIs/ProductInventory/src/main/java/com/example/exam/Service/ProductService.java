package com.example.exam.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.exam.Dao.ProductDao;
import com.example.exam.Model.ProductEntity;
import java.math.BigDecimal;
@Service
public class ProductService {
    private final ProductDao dao;
    public ProductService(ProductDao dao) { this.dao = dao; }
    private ProductEntity require(Long id) {
        ProductEntity item = dao.getId(id);
        if (item == null) throw new java.util.NoSuchElementException("ProductEntity not found with id: " + id);
        return item;
    }
    public ProductEntity add(ProductEntity item) {

        return dao.add(item);
    }
    public List<ProductEntity> getAll() { return dao.getAll(); }
    public ProductEntity getById(Long id) { return require(id); }
    public ProductEntity update(Long id, ProductEntity item) {
        ProductEntity old = require(id);

        item.setProductId(id);
        return dao.save(item);
    }
    public void delete(Long id) { require(id); dao.delete(id); }
    public List<ProductEntity> byCategory(String c) { return dao.byCategory(c); }
public List<ProductEntity> lowStock() { return dao.lowStock(10); }
public BigDecimal inventoryValue() {
    return dao.getAll().stream().map(p -> p.getPrice().multiply(BigDecimal.valueOf(p.getQuantity())))
        .reduce(BigDecimal.ZERO, BigDecimal::add);
}

}
