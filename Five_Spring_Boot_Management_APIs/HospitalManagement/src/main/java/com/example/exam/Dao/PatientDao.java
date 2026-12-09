package com.example.exam.Dao;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.example.exam.Model.PatientEntity;
import com.example.exam.Repository.PatientRepository;

@Repository
public class PatientDao {
    private final PatientRepository repository;
    public PatientDao(PatientRepository repository) { this.repository = repository; }
    public PatientEntity add(PatientEntity item) { return repository.save(item); }
    public List<PatientEntity> getAll() { return repository.findAll(); }
    public PatientEntity getId(Long id) { return repository.findById(id).orElse(null); }
    public void delete(Long id) { repository.deleteById(id); }
    public PatientEntity save(PatientEntity item) { return repository.save(item); }
    public List<PatientEntity> byDoctor(String doctor) { return repository.findByDoctorNameContainingIgnoreCase(doctor); }
public List<PatientEntity> byDisease(String disease) { return repository.findByDiseaseContainingIgnoreCase(disease); }
public List<PatientEntity> aboveAge(int age) { return repository.findByAgeGreaterThan(age); }

}
