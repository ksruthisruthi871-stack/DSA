package com.example.exam.Model;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "students")
@Data
public class StudentEntity {
    @Id\n    @GeneratedValue(strategy = GenerationType.IDENTITY)\n    private Long studentId;\n    private String studentName;\n    private String email;\n    private String department;\n    private int semester;\n    private String phoneNumber;\n    private double percentage;\n
}
