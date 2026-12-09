package com.example.exam.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.exam.Model.PatientEntity;
import java.math.BigDecimal;
public interface PatientRepository extends JpaRepository<PatientEntity, Long> {
    List<PatientEntity> findByDoctorNameContainingIgnoreCase(String doctorName);
List<PatientEntity> findByDiseaseContainingIgnoreCase(String disease);
List<PatientEntity> findByAgeGreaterThan(int age);

}
