package com.example.college_crud.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data

public class LecturereRequestDto {

    @NotNull
    private String name;

    @NotNull
    private String email;

    @NotNull
    private String age;

    @NotNull
    private String nic;

    @NotNull
    private String field;
}
