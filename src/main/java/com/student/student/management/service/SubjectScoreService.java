package com.student.student.management.service;

import com.student.student.management.dto.MarksDTO;
import com.student.student.management.entity.SubjectScore;
import com.student.student.management.repository.SubjectScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectScoreService {

    @Autowired
    SubjectScoreRepository repository;

    //AddScore
    public SubjectScore add(MarksDTO dto, int studentId){
        SubjectScore scores = dto.toEntity(studentId);
        return repository.save(scores);
    }


    public List<SubjectScore> findByStudentId(int studentID) {
        return repository.findByStudentId(studentID);
    }
}
