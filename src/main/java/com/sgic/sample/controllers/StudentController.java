package com.sgic.sample.controllers;

import com.sgic.sample.entities.Student;
import com.sgic.sample.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.sgic.sample.dtos.StudentRequest;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController{
      @Autowired
      private final StudentService studentService;


    public  StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

//    @GetMapping("/print")
//    public String print(){
//        return studentService.getAppname();
//    }

    @PostMapping
    public Student save(@RequestBody StudentRequest request) {
        Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setAge(request.getAge());
        return studentService.saveStudent(student);
    }

    @GetMapping
    public List<Student> call(){
        return studentService.getStudents();
    }

    @GetMapping("/{id}")
    public Optional<Student> getbody(@PathVariable Long id){
        return studentService.getStudentbyid(id);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody StudentRequest request) {
        Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setAge(request.getAge());
        student.setId(id);
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/{id}")
    public  void delete(@PathVariable Long id){
        studentService.deleteStudent(id);
    }

}
