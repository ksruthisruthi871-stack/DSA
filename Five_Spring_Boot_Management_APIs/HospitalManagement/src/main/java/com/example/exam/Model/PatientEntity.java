package com.example.exam.Model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
@Entity
@Table(name = "patients")
@Data
public class PatientEntity {
    @Id\n    @GeneratedValue(strategy = GenerationType.IDENTITY)\n    private Long patientId;\n    private String patientName;\n    private int age;\n    private String gender;\n    private String phoneNumber;\n    private String disease;\n    private String doctorName;\n    private LocalDate admissionDate;\n
}
