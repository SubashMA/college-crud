package com.example.college_crud.mapper;

import com.example.college_crud.dto.request.StudentRequestDto;
import com.example.college_crud.dto.response.StudentResopnseDto;
import com.example.college_crud.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public static StudentResopnseDto toResponseDto(Student student) {
        StudentResopnseDto studentResopnseDto = new StudentResopnseDto();
        studentResopnseDto.setId(student.getId());
        studentResopnseDto.setSname(student.getSname());
        studentResopnseDto.setSemail(student.getSemail());
        studentResopnseDto.setAge(student.getSage());
        studentResopnseDto.setSpecialization(student.getSpecialization());
        return studentResopnseDto;
    }

    public Student toEntity(StudentRequestDto studentRequestDto) {
        Student student = new Student();
        student.setSname(studentRequestDto.getSname());
        student.setSemail(studentRequestDto.getSemail());
        student.setSage(studentRequestDto.getAge());
        student.setSpecialization(studentRequestDto.getSpecialization());
        return student;
    }
}
