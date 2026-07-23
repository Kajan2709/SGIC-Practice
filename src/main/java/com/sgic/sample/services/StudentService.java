package com.sgic.sample.services;

import com.sgic.sample.entities.Student;
import com.sgic.sample.responstory.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
//    @Value("${app.name}")
//    private String appname;
//    @Value("${app.version}")
//    private String appversion;

//    public String getAppname() {
//        return "App Name :- " +appname+ " & App Version:- "+appversion;
//    }

    @Autowired
    private StudentRepository StudentRepository;

    //insert
    public Student saveStudent(Student student) {
        return StudentRepository.save(student);
    }

    //get all
    public  List<Student> getStudents(){
        return StudentRepository.findAll();
    }

    public Optional<Student> getStudentbyid(Long id){
        return StudentRepository.findById(id);
    }

    //update
    public Student updateStudent(Student student){
        return StudentRepository.save(student);
    }

    //delete
    public void deleteStudent(Long id) {
        StudentRepository.deleteById(id);
    }
}
