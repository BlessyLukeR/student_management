package com.student.student.management.controller;

import com.student.student.management.dto.MarksDTO;
import com.student.student.management.dto.StudentDTO;
import com.student.student.management.dto.StudentResponse;
import com.student.student.management.entity.Student;
import com.student.student.management.entity.SubjectScore;
import com.student.student.management.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("api/student")
public class StudentController {

    @Autowired
    StudentService service;

//    @GetMapping
//    public List<Student> display(){
//        return service.display();
//    }

//    @GetMapping("/{name}")
//    public List<Student> findByName(@PathVariable("name") String firstName){
//        return service.findByName(firstName);
//    }

    @GetMapping()
    public List<StudentDTO> findAll(@RequestParam(name = "isPercentageRequired", defaultValue = "false", required = false) boolean isPercentageRequired) {
        return service.findAll(isPercentageRequired);
    }
//    public List<Student> findByName(
//            @RequestParam(name = "name",required = false) String firstName
//            //@RequestParam(name = "age", required = false) int age
//
//    ){
//        if(firstName!=null){
//            return service.findByFirstName(firstName);
//        }
//        else {
//            return service.findAll();
//        }
//    }

    @PostMapping
    public StudentResponse save(@RequestBody Student student) {
        log.info("save - in");
        log.info("calling service");
        StudentResponse response = new StudentResponse();
        student = service.create(student);
        response.setResult(student);
        response.setException(null);

        return response;
    }

    @GetMapping("/add")
    public String add() {
        throw new ArithmeticException();
    }
//api/student/age?age=10
//    @GetMapping("/age/greaterthan")
//    public List<Student> findByAgeGreaterThan(@RequestParam(name = "greaterThanAge", required = false ) int age){
//        return service.findByAgeGreaterThan(age);
//    }
//
//    @GetMapping("/age/lessthan")
//    public List<Student> findByAgeLessThan(@RequestParam(name = "ageLessThan", required = false) int age){
//        return service.findByAgeLessThan(age);
//    }

    @GetMapping("/age")
    public List<Student> findByAge(
            @RequestParam(name = "min", required = false) Integer min,
            @RequestParam(name = "max", required = false) Integer max
    ) {
        return service.findByAge(min, max);
    }

    // baseurl/{id}/mark
    @PostMapping("{studentId}/mark")
    public SubjectScore add(
            @PathVariable int studentId,
            @RequestBody MarksDTO marksDTO
    ) {
        return service.addMark(studentId, marksDTO);
    }


    @GetMapping("/{studentId}")
    public StudentDTO findById(
            @PathVariable int studentId,
            @RequestParam(required = false, defaultValue = "false", name = "isPercentageRequired") boolean isPercentReq
    ) {
        return service.findById(studentId, isPercentReq);
    }

    @GetMapping("/topper")
    public List<StudentDTO> findToppers(
            @RequestParam(name = "top", defaultValue = "3", required = false) int top
    ) {
        return service.getToppers(top);
    }


}
