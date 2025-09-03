package com.backend.backend.controller;

import com.backend.backend.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    List<Student> students=new ArrayList<>();

    //create
    @PostMapping("/add")
    public String addStudent(@RequestBody Student student){
        students.add(student);
        System.out.println("Student added successfully");
        return "Added Student...";
    }

    //Read
    @GetMapping("/all")
    public List<Student> getAllStudents(){
        return students;
    }

    //update student
    @PutMapping("/update/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student newStudent){
        for (Student s:students){
            if(s.getId()==id){
                s.setName(newStudent.getName());
                s.setEmail(newStudent.getEmail());
                return "Student Updated";
            }
        }
        return "Student not found";
    }

    //delete
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id){
        students.removeIf(s->s.getId()==id);
        return "Student deleted";
    }
}
