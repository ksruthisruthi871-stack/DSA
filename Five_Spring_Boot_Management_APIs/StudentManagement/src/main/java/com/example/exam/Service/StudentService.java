package com.example.exam.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.exam.Dao.StudentDao;
import com.example.exam.Model.StudentEntity;

@Service
public class StudentService {
    private final StudentDao dao;
    public StudentService(StudentDao dao) { this.dao = dao; }
    private StudentEntity require(Long id) {
        StudentEntity item = dao.getId(id);
        if (item == null) throw new java.util.NoSuchElementException("StudentEntity not found with id: " + id);
        return item;
    }
    public StudentEntity add(StudentEntity item) {
        if (dao.emailExists(item.getEmail())) throw new IllegalArgumentException("Email already registered");
        return dao.add(item);
    }
    public List<StudentEntity> getAll() { return dao.getAll(); }
    public StudentEntity getById(Long id) { return require(id); }
    public StudentEntity update(Long id, StudentEntity item) {
        StudentEntity old = require(id);
        if (!old.getEmail().equalsIgnoreCase(item.getEmail()) && dao.emailExists(item.getEmail())) throw new IllegalArgumentException("Email already registered");
        item.setStudentId(id);
        return dao.save(item);
    }
    public void delete(Long id) { require(id); dao.delete(id); }
    public List<StudentEntity> byDepartment(String d) { return dao.byDepartment(d); }
public List<StudentEntity> abovePercentage() { return dao.abovePercentage(75); }

}
