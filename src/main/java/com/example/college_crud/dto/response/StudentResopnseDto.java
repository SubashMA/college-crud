package com.example.college_crud.dto.response;

import lombok.Data;

import java.util.UUID;

@Data

public class StudentResopnseDto {
    private UUID id;
    private String sname;
    private String semail;
    private String age;
    private String Specialization;
}
