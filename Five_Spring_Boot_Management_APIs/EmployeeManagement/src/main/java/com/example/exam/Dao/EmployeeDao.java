package com.example.exam.Dao;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.example.exam.Model.EmployeeEntity;
import com.example.exam.Repository.EmployeeRepository;
import java.math.BigDecimal;
@Repository
public class EmployeeDao {
    private final EmployeeRepository repository;
    public EmployeeDao(EmployeeRepository repository) { this.repository = repository; }
    public EmployeeEntity add(EmployeeEntity item) { return repository.save(item); }
    public List<EmployeeEntity> getAll() { return repository.findAll(); }
    public EmployeeEntity getId(Long id) { return repository.findById(id).orElse(null); }
    public void delete(Long id) { repository.deleteById(id); }
    public EmployeeEntity save(EmployeeEntity item) { return repository.save(item); }
    public boolean emailExists(String email) { return repository.existsByEmail(email); }
public List<EmployeeEntity> byDepartment(String department) { return repository.findByDepartmentIgnoreCase(department); }
public List<EmployeeEntity> aboveSalary(BigDecimal salary) { return repository.findBySalaryGreaterThan(salary); }

}
