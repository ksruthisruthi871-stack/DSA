package com.example.exam.Controller;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import com.example.exam.Model.ProductEntity;
import com.example.exam.Service.ProductService;
@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }
    @PostMapping public ProductEntity add(@RequestBody ProductEntity item) { return service.add(item); }
    @GetMapping public List<ProductEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public ProductEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PutMapping("/{id}") public ProductEntity update(@PathVariable Long id, @RequestBody ProductEntity item) { return service.update(id, item); }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) { service.delete(id); return "ProductEntity deleted successfully"; }
    @GetMapping("/category/{category}") public List<ProductEntity> byCategory(@PathVariable String category) { return service.byCategory(category); }
@GetMapping("/low-stock") public List<ProductEntity> lowStock() { return service.lowStock(); }
@GetMapping("/inventory-value") public BigDecimal inventoryValue() { return service.inventoryValue(); }

}
