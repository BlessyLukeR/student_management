package com.student.student.management.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.student.student.management.entity.Student;
import com.student.student.management.entity.SubjectScore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder

@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StudentDTO {

    //student data with score details
    //not returning student and score id

    private int id;
    private String name;
    private Integer standard;
    private int age;
    private List<MarksDTO> marks;
    private Double percentage;

    public StudentDTO toStudentDTO(Student student, List<SubjectScore> subjectScore, boolean isPercentageRequired){

        StudentDTO dto = new StudentDTO();

        dto.setId(student.getId());
        dto.setName(student.getFirstName()+" "+student.getLastName());
        dto.setStandard(student.getStandard());
        dto.setAge(student.getAge());
        dto.setMarks(subjectScore.stream().map(MarksDTO:: toMarkDTO).toList());
        if(isPercentageRequired){
            calculatePercentage(dto);
        }
        return dto;

    }

    private void calculatePercentage(StudentDTO dto) {
        double avg = dto.getMarks().stream().mapToDouble(MarksDTO::getMarks).average().getAsDouble();

        dto.setPercentage(avg);
    }

    public StudentDTO toStudentDTOBuilder(Student student, List<SubjectScore> subjectScore, boolean isPercentageRequired){

        StudentDTO dto = StudentDTO.builder().id(10).age(10).name("Blessy").build();

        dto.setId(student.getId());
        dto.setName(student.getFirstName()+" "+student.getLastName());
        dto.setStandard(student.getStandard());
        dto.setAge(student.getAge());
        dto.setMarks(subjectScore.stream().map(MarksDTO:: toMarkDTO).toList());
        if(isPercentageRequired){
            calculatePercentage(dto);
        }
        return dto;

    }




}
