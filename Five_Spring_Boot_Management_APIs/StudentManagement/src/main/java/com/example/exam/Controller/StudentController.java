package com.example.exam.Controller;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import com.example.exam.Model.StudentEntity;
import com.example.exam.Service.StudentService;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }
    @PostMapping public StudentEntity add(@RequestBody StudentEntity item) { return service.add(item); }
    @GetMapping public List<StudentEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public StudentEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PutMapping("/{id}") public StudentEntity update(@PathVariable Long id, @RequestBody StudentEntity item) { return service.update(id, item); }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) { service.delete(id); return "StudentEntity deleted successfully"; }
    @GetMapping("/department/{department}") public List<StudentEntity> byDepartment(@PathVariable String department) { return service.byDepartment(department); }
@GetMapping("/above-75") public List<StudentEntity> above75() { return service.abovePercentage(); }

}
