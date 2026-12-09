package com.example.exam.Dao;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.example.exam.Model.StudentEntity;
import com.example.exam.Repository.StudentRepository;

@Repository
public class StudentDao {
    private final StudentRepository repository;
    public StudentDao(StudentRepository repository) { this.repository = repository; }
    public StudentEntity add(StudentEntity item) { return repository.save(item); }
    public List<StudentEntity> getAll() { return repository.findAll(); }
    public StudentEntity getId(Long id) { return repository.findById(id).orElse(null); }
    public void delete(Long id) { repository.deleteById(id); }
    public StudentEntity save(StudentEntity item) { return repository.save(item); }
    public boolean emailExists(String email) { return repository.existsByEmail(email); }
public List<StudentEntity> byDepartment(String department) { return repository.findByDepartmentIgnoreCase(department); }
public List<StudentEntity> abovePercentage(double percentage) { return repository.findByPercentageGreaterThan(percentage); }

}
