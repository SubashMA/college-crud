package com.example.college_crud.dto.response;

import lombok.Data;

import java.util.UUID;

@Data

public class LecturerResponseDto {
    private UUID id;
    private String name;
    private String email;
    private String age;
    private String nic;
    private String field;

}
