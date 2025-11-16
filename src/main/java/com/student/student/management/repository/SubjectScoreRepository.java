package com.student.student.management.repository;

import com.student.student.management.entity.SubjectScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectScoreRepository extends JpaRepository<SubjectScore,Integer> {

    List<SubjectScore> findByStudentId(int studentID);
}
