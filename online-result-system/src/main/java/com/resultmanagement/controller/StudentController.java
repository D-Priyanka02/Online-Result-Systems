package com.resultmanagement.controller;

import com.resultmanagement.model.Result;
import com.resultmanagement.repository.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@CrossOrigin
public class StudentController {

    @Autowired
    private ResultRepository resultRepository;

    @GetMapping("/result/{rollNo}")
    public List<Result> getStudentResult(@PathVariable String rollNo) {
        return resultRepository.findByRollNo(rollNo);
    }
}
