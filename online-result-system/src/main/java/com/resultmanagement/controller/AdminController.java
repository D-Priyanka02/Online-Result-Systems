package com.resultmanagement.controller;

import com.resultmanagement.model.Admin;
import com.resultmanagement.model.Result;
import com.resultmanagement.model.Student;
import com.resultmanagement.repository.AdminRepository;
import com.resultmanagement.repository.ResultRepository;
import com.resultmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ResultRepository resultRepository;

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        Optional<Admin> admin = adminRepository.findByUsername(username);
        if (admin.isPresent() && admin.get().getPassword().equals(password)) {
            return "SUCCESS";
        }
        return "FAIL";
    }

    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student s) {
        return studentRepository.save(s);
    }

    @PostMapping("/addResult")
    public Result addResult(@RequestBody Result r) {
        return resultRepository.save(r);
    }

    @GetMapping("/students")
    public List<Student> allStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/results")
    public List<Result> allResults() {
        return resultRepository.findAll();
    }
}
