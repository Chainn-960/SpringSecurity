package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.repo.UserRepo;
import com.example.SpringSecurity.repo.UsersRepo;

import java.util.ArrayList;
import java.util.List;

//import org.apache.catalina.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.example.SpringSecurity.model.Student;
import com.example.SpringSecurity.model.Users;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class StudentController {

    private final AuthenticationManager authenticationManager;
    //private final UserRepo userRepo;
    private final UserRepo userRepo;

    private final PasswordEncoder passwordEncoder;

    private List<Student> students = new ArrayList<>(List.of(
            new Student(1, "Akkulu", 20),
            new Student(2, "Siva", 30)
    ));

    public StudentController(AuthenticationManager authenticationManager,
                             UserRepo userRepo,
                             PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }

    @PostMapping("/register")
    public Users register(@RequestBody Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepo.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody Users request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        return "Login Successful";
    }
}