package com.example.studentjpa.service;

import com.example.studentjpa.dto.StudentRequestDto;
import com.example.studentjpa.dto.StudentResponseDto;

import java.util.List;

public interface StudentService {

    StudentResponseDto createStudent(
            StudentRequestDto dto
    );

    List<StudentResponseDto> getAllStudents();

    StudentResponseDto getStudentById(
            Long id
    );

    void deleteStudent(Long id);
}