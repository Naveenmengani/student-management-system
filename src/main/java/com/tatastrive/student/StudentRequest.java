package com.tatastrive.student;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record StudentRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Size(max = 80) String dept,
        @NotBlank @Email @Size(max = 200) String email,
        @NotNull @Past LocalDate dob) {
    void copyTo(Student target) {
        target.setName(name.strip());
        target.setDept(dept.strip());
        target.setEmail(email.strip());
        target.setDob(dob);
    }
}
