package com.student.student.management.service;

import com.student.student.management.dto.MarksDTO;
import com.student.student.management.dto.StudentDTO;
import com.student.student.management.entity.Student;
import com.student.student.management.entity.SubjectScore;
import com.student.student.management.exception.AgeValidationException;
import com.student.student.management.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class StudentService {

    @Autowired
    StudentRepository repository;

    @Autowired
    SubjectScoreService subjectScoreService;


    //Create student
    public Student create(Student student) {
        log.info("student create");
        if (student.getAge() > 19) {
            throw new AgeValidationException("Age limit exceeeded. Given age: " + student.getAge());
        }
        return repository.save(student);
    }

    //Update Student
    public Student updateFirstName(String firstName, int id) {
        Optional<Student> studentOptional = repository.findById(id);
        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            student.setFirstName(firstName);
            return repository.save(student);
        }
        return null;
    }

    //Display based on Name
    public List<Student> findByFirstName(String firstName) {
        return repository.findByFirstNameIgnoreCaseContaining(firstName);
    }

    public List<Student> finsByLastName(Student lastName) {
        return repository.findByLastNameLikeIgnoreCase("%" + lastName + "%");
    }

    //DisplayAllStudents
    public List<StudentDTO> findAll(boolean isPercentageRequired) {
        return repository.findAll().stream().map(x -> findById(x.getId(), isPercentageRequired)).toList();
    }

    //Dsiplay student greter than age
    public List<Student> findByAgeGreaterThan(int age) {
        return repository.findByAgeGreaterThan(age);
    }

    //Dsiplay student greter than age
    public List<Student> findByAgeLessThan(int age) {
        return repository.findByAgeLessThan(age);
    }

    public List<Student> findByAge(Integer min, Integer max) {
        if (min == null) {
            min = 3;
        }
        if (max == null) {
            max = 19;
        }
        return repository.findByAge(min, max);
    }

    public SubjectScore addMark(int studentId, MarksDTO subjectScore) {
        if (repository.findById(studentId).isEmpty()) {
            System.out.println("Student Not found");
            return null;
        }

        return subjectScoreService.add(subjectScore, studentId);

    }

    public StudentDTO findById(int studentID, boolean isPercentageRequired) {
        Student student = repository.findById(studentID).orElse(null);
        if (student == null) {
            return null;
        }
        List<SubjectScore> subjectScores = subjectScoreService.findByStudentId(studentID);

        StudentDTO studentDTO = new StudentDTO();


        return studentDTO.toStudentDTO(student, subjectScores, isPercentageRequired);
    }


    public List<StudentDTO> getToppers(int top) {
        List<StudentDTO> students = findAll(true);
        return students.stream().sorted(Comparator.comparing(StudentDTO::getPercentage)).toList().reversed().stream().limit(top).toList();
    }
}

