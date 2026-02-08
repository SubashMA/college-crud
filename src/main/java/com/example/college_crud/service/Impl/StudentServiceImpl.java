package com.example.college_crud.service.Impl;

import com.example.college_crud.dto.request.StudentRequestDto;
import com.example.college_crud.dto.response.StudentResopnseDto;
import com.example.college_crud.entity.Student;
import com.example.college_crud.mapper.StudentMapper;
import com.example.college_crud.repository.StudentRepository;
import com.example.college_crud.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentResopnseDto> gellAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentResopnseDto> studentResopnseDtos =students.stream().map(student ->StudentMapper.toResponseDto(student)).toList();
        return studentResopnseDtos;
    }

    public StudentResopnseDto getbyIdd
}
