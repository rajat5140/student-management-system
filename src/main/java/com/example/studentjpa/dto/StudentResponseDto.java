package com.example.studentjpa.dto;

import com.example.studentjpa.entity.StudentStatus;
import lombok.*;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponseDto {

    private Long id;

    private String name;

    private String email;

    private String mobile;

    private Integer age;

    private StudentStatus status;

    private AddressDto address;

    private Set<CourseDto> courses;
}