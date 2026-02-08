package com.example.college_crud.service;

import com.example.college_crud.dto.request.StudentRequestDto;
import com.example.college_crud.dto.response.StudentResopnseDto;

import java.util.List;

public interface StudentService {
    public List<StudentResopnseDto> gellAllStudents();
}
