package com.example.college_crud.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NonNull;

import java.util.UUID;

@Data

public class StudentRequestDto {

    @NotNull
    private String sname;

    @NotNull
    @Email(message = "Please enter a valid email")
    private String semail;

    @NotNull
    private String age;

    @NotNull
    private String Specialization;
}
