package com.example.exam.Model;
    import jakarta.persistence.*;
    import lombok.Data;
    import java.math.BigDecimal;
import java.time.LocalDate;
    @Entity
    @Table(name = "employees")
    @Data
    public class EmployeeEntity {
        @Id\n    @GeneratedValue(strategy = GenerationType.IDENTITY)\n    private Long employeeId;\n    private String employeeName;\n    private String email;\n    private String department;\n    private String designation;\n    private BigDecimal salary;\n    private LocalDate joiningDate;\n
    }
