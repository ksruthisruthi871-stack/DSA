package com.example.exam.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.exam.Model.EmployeeEntity;
import java.math.BigDecimal;
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
    boolean existsByEmail(String email);
List<EmployeeEntity> findByDepartmentIgnoreCase(String department);
List<EmployeeEntity> findBySalaryGreaterThan(BigDecimal salary);

}
