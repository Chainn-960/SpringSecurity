package com.example.SpringSecurity.controller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringSecurity.model.Student;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class Studentcontroler {


    private List<Student> students = new ArrayList<>(List.of(
        new Student(1, "Akkulu", 20),
        new Student(2, "Siva", 30)
    ));

    @GetMapping("/students")
  public List<Student> getStudents(){
    
     return students;
  }
   @GetMapping("/csrf-token")
   public  CsrfToken getCsrfToken(HttpServletRequest request){
    return (CsrfToken)request.getAttribute("_csrf");
    

}

  @PostMapping("/students")
  public Student addStudent(@RequestBody Student student ) {
      
   students.add(student);
      
      return student;
  }
  
    
}