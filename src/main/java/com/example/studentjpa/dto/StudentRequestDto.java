package com.example.studentjpa.dto;

import com.example.studentjpa.entity.StudentStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.Set;

@Data
public class StudentRequestDto {

    @NotBlank
    @Size(min = 3, max = 50)
    private String name;

    @Email
    private String email;

    @Pattern(
            regexp = "^[0-9]{10}$"
    )
    private String mobile;

    @Min(18)
    @Max(60)
    private Integer age;

    private StudentStatus status;

    private AddressDto address;

    private Set<CourseDto> courses;
}