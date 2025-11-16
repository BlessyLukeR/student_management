package com.student.student.management.repository;

import com.student.student.management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByFirstNameIgnoreCaseContaining(String firstName);
    List<Student> findByLastNameLikeIgnoreCase(String lastName);
    @Query(value = "select * from Student s where s.age > :age",nativeQuery = true)
    List<Student> findByAgeGreaterThan(int age);

    @Query(value = "select * from Student s where s.age < :age", nativeQuery = true)
    List<Student> findByAgeLessThan(int age);

    @Query(value = "select * from Student s where s.age between :min and :max", nativeQuery = true)
    List<Student> findByAge(int min, int max);
}
