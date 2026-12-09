package com.example.exam.Controller;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import com.example.exam.Model.PatientEntity;
import com.example.exam.Service.PatientService;
@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;
    public PatientController(PatientService service) { this.service = service; }
    @PostMapping public PatientEntity add(@RequestBody PatientEntity item) { return service.add(item); }
    @GetMapping public List<PatientEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public PatientEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PutMapping("/{id}") public PatientEntity update(@PathVariable Long id, @RequestBody PatientEntity item) { return service.update(id, item); }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) { service.delete(id); return "PatientEntity deleted successfully"; }
    @GetMapping("/doctor/{doctorName}") public List<PatientEntity> byDoctor(@PathVariable String doctorName) { return service.byDoctor(doctorName); }
@GetMapping("/disease/{disease}") public List<PatientEntity> byDisease(@PathVariable String disease) { return service.byDisease(disease); }
@GetMapping("/above-60") public List<PatientEntity> above60() { return service.aboveAge(); }

}
