package com.example.college_crud.mapper;

import com.example.college_crud.dto.request.LecturereRequestDto;
import com.example.college_crud.dto.response.LecturerResponseDto;
import com.example.college_crud.entity.Lecturer;
import org.springframework.stereotype.Component;

@Component
public class LecturerMapper {

    public Lecturer toEntity(LecturereRequestDto lecturerRequestDto) {
//        if (lecturerRequestDto == null) {
//            return null;
//        }
        Lecturer lecturer = new Lecturer();
        lecturer.setName(lecturerRequestDto.getName());
        lecturer.setAge(lecturerRequestDto.getAge());
        lecturer.setNic(lecturerRequestDto.getNic());
        lecturer.setField(lecturerRequestDto.getField());
        return lecturer;
    }

    public LecturerResponseDto toResponseDto(Lecturer lecturer) {
//        if (lecturer == null) {
//            return null;
//        }
        LecturerResponseDto responseDto = new LecturerResponseDto();
        responseDto.setId(lecturer.getId());
        responseDto.setName(lecturer.getName());
        responseDto.setAge(lecturer.getAge());
        responseDto.setNic(lecturer.getNic());
        responseDto.setField(lecturer.getField());
        return responseDto;
    }
}
