package com.example.studentjpa.service.impl;

import com.example.studentjpa.dto.StudentRequestDto;
import com.example.studentjpa.dto.StudentResponseDto;
import com.example.studentjpa.entity.Student;
import com.example.studentjpa.exception.ResourceNotFoundException;
import com.example.studentjpa.repository.StudentRepository;
import com.example.studentjpa.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl
        implements StudentService {

    private final StudentRepository repository;

    private final ModelMapper mapper;

    @Override
    public StudentResponseDto createStudent(
            StudentRequestDto dto
    ) {

        Student student =
                mapper.map(dto, Student.class);

        Student savedStudent =
                repository.save(student);

        return mapper.map(
                savedStudent,
                StudentResponseDto.class
        );
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {

        return repository.findAll()
                .stream()
                .map(student ->
                        mapper.map(
                                student,
                                StudentResponseDto.class
                        )
                )
                .toList();
    }

    @Override
    public StudentResponseDto getStudentById(
            Long id
    ) {

        Student student =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Student Not Found"
                                )
                        );

        return mapper.map(
                student,
                StudentResponseDto.class
        );
    }

   @Override
public void deleteStudent(Long id) {

    Student student =
            repository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Student Not Found With ID : " + id
                            )
                    );

    repository.delete(student);
}
}