package com.practice.online_jugde.problem.service;


import com.practice.online_jugde.problem.model.Problem;
import com.practice.online_jugde.problem.model.TestCase;

import java.util.List;

public interface ProblemService {

    Problem create(Problem problem);

    Problem addTestCase(Long problemId, TestCase testCase);

    List<Problem> findAll();
}
