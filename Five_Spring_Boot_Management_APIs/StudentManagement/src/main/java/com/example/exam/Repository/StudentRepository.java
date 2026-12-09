package com.example.exam.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.exam.Model.StudentEntity;
import java.math.BigDecimal;
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    boolean existsByEmail(String email);
List<StudentEntity> findByDepartmentIgnoreCase(String department);
List<StudentEntity> findByPercentageGreaterThan(double percentage);

}
