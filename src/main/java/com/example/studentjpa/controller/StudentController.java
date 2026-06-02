package com.example.studentjpa.controller;

import com.example.studentjpa.dto.StudentRequestDto;
import com.example.studentjpa.dto.StudentResponseDto;
import com.example.studentjpa.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @PostMapping
    public StudentResponseDto createStudent(
            @Valid @RequestBody StudentRequestDto dto
    ) {

        return service.createStudent(dto);
    }

    @GetMapping
    public List<StudentResponseDto> getAllStudents() {

        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentResponseDto getStudentById(
            @PathVariable Long id
    ) {

        return service.getStudentById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(
            @PathVariable Long id
    ) {

        service.deleteStudent(id);

        return "Student Deleted Successfully";
    }
}