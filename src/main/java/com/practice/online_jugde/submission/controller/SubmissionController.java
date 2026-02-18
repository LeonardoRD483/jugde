package com.practice.online_jugde.submission.controller;

import com.practice.online_jugde.submission.model.Submission;
import com.practice.online_jugde.submission.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService service;

    @PostMapping
    public Submission submit(@RequestBody Submission submission) {
        return service.submit(submission);
    }

    @GetMapping("/user/{userId}")
    public List<Submission> byUser(@PathVariable Long userId) {
        return service.findByUser(userId);
    }
}
