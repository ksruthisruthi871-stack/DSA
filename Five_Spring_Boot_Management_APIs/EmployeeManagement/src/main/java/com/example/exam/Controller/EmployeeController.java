package com.example.exam.Controller;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import com.example.exam.Model.EmployeeEntity;
import com.example.exam.Service.EmployeeService;
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service) { this.service = service; }
    @PostMapping public EmployeeEntity add(@RequestBody EmployeeEntity item) { return service.add(item); }
    @GetMapping public List<EmployeeEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public EmployeeEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PutMapping("/{id}") public EmployeeEntity update(@PathVariable Long id, @RequestBody EmployeeEntity item) { return service.update(id, item); }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) { service.delete(id); return "EmployeeEntity deleted successfully"; }
    @GetMapping("/department/{department}") public List<EmployeeEntity> byDepartment(@PathVariable String department) { return service.byDepartment(department); }
@GetMapping("/salary/above-50000") public List<EmployeeEntity> above50000() { return service.aboveSalary(); }
@PutMapping("/{id}/salary") public EmployeeEntity updateSalary(@PathVariable Long id, @RequestParam BigDecimal salary) { return service.updateSalary(id, salary); }

}
