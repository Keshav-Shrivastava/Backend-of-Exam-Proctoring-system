package com.exam.proctoring.controller;

import com.exam.proctoring.entity.Exam;
import com.exam.proctoring.repository.ExamRepository;
import com.exam.proctoring.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
@CrossOrigin("*")
public class ExamController {

    @Autowired
    private ExamRepository repo;

    @GetMapping
    public List<Exam> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Exam create(@RequestBody Exam exam) {
        return repo.save(exam);
    }
}