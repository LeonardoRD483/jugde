package com.practice.online_jugde.problem.controller;

import com.practice.online_jugde.problem.model.Problem;
import com.practice.online_jugde.problem.model.TestCase;
import com.practice.online_jugde.problem.service.ProblemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
@RequiredArgsConstructor
public class ProblemController {

    private final ProblemService service;

    @PostMapping
    public Problem create(@RequestBody Problem problem) {
        return service.create(problem);
    }

    @PostMapping("/{problemId}/testcases")
    public Problem addTestCase(@PathVariable Long problemId,
                               @RequestBody TestCase testCase) {
        return service.addTestCase(problemId, testCase);
    }

    @GetMapping
    public List<Problem> findAll() {
        return service.findAll();
    }
}
