package com.example.exam.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.exam.Dao.EmployeeDao;
import com.example.exam.Model.EmployeeEntity;
import java.math.BigDecimal;
@Service
public class EmployeeService {
    private final EmployeeDao dao;
    public EmployeeService(EmployeeDao dao) { this.dao = dao; }
    private EmployeeEntity require(Long id) {
        EmployeeEntity item = dao.getId(id);
        if (item == null) throw new java.util.NoSuchElementException("EmployeeEntity not found with id: " + id);
        return item;
    }
    public EmployeeEntity add(EmployeeEntity item) {
        if (dao.emailExists(item.getEmail())) throw new IllegalArgumentException("Email already registered");
        return dao.add(item);
    }
    public List<EmployeeEntity> getAll() { return dao.getAll(); }
    public EmployeeEntity getById(Long id) { return require(id); }
    public EmployeeEntity update(Long id, EmployeeEntity item) {
        EmployeeEntity old = require(id);
        if (!old.getEmail().equalsIgnoreCase(item.getEmail()) && dao.emailExists(item.getEmail())) throw new IllegalArgumentException("Email already registered");
        item.setEmployeeId(id);
        return dao.save(item);
    }
    public void delete(Long id) { require(id); dao.delete(id); }
    public List<EmployeeEntity> byDepartment(String d) { return dao.byDepartment(d); }
public List<EmployeeEntity> aboveSalary() { return dao.aboveSalary(new BigDecimal("50000")); }
public EmployeeEntity updateSalary(Long id, BigDecimal salary) {
    EmployeeEntity e = require(id); e.setSalary(salary); return dao.save(e);
}

}
