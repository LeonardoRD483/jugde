package com.practice.online_jugde.problem.service.impl;

import com.practice.online_jugde.problem.model.Problem;
import com.practice.online_jugde.problem.model.TestCase;
import com.practice.online_jugde.problem.repository.ProblemRepository;
import com.practice.online_jugde.problem.service.ProblemService;
import com.practice.online_jugde.shared.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProblemServiceImpl implements ProblemService {

    private final ProblemRepository repository;

    @Override
    public Problem create(Problem problem) {
        return repository.save(problem);
    }

    @Override
    @Transactional
    public Problem addTestCase(Long problemId, TestCase testCase) {

        Problem problem = repository.findById(problemId)
                .orElseThrow(() -> new NotFoundException("Problem not found"));

        testCase.setProblem(problem);
        problem.getTestCases().add(testCase);

        return problem;
    }

    @Override
    public List<Problem> findAll() {
        return repository.findAll();
    }
}
