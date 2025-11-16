package com.student.student.management.dto;

import com.student.student.management.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {

    private Student result;
    private StudentException exception;

}
