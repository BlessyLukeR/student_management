package com.student.student.management.dto;

import com.student.student.management.entity.SubjectScore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MarksDTO {

    private String subjectName;
    private float marks;
    private int yearOfExam;

    public static MarksDTO toMarkDTO(SubjectScore score){
        MarksDTO dto = new MarksDTO();

        dto.setMarks(score.getMarks());
        dto.setSubjectName(score.getSubjectName());
        dto.setYearOfExam(score.getYearOfExam());

        return dto;
    }

    public SubjectScore toEntity(int studentId){
        SubjectScore entity = new SubjectScore();

        entity.setSubjectName(this.getSubjectName());
        entity.setMarks(this.getMarks());
        entity.setYearOfExam(this.getYearOfExam());
        entity.setStudentId(studentId);

        return entity;

    }
}
