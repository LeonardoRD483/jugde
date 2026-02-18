package com.practice.online_jugde.submission.service.impl;

import com.practice.online_jugde.jugde.factory.CodeExecutorFactory;
import com.practice.online_jugde.problem.model.TestCase;
import com.practice.online_jugde.problem.repository.ProblemRepository;
import com.practice.online_jugde.submission.model.Submission;
import com.practice.online_jugde.submission.repository.SubmissionRepository;
import com.practice.online_jugde.submission.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository repository;
    private final ProblemRepository problemRepository;
    private final CodeExecutorFactory factory;

    @Override
    @Transactional
    public Submission submit(Submission submission) {

        submission.setSubmittedAt(LocalDateTime.now());

        var problem = problemRepository.findById(
                submission.getProblem().getId()
        ).orElseThrow();

        var executor = factory.get(submission.getLanguage());

        for (TestCase testCase : problem.getTestCases()) {

            var result = executor.execute(
                    submission.getSourceCode(),
                    testCase.getInputData()
            );

            if (!result.isSuccess() ||
                    !result.getOutput().equals(testCase.getExpectedOutput())) {

                submission.setVerdict("WRONG_ANSWER");
                return repository.save(submission);
            }
        }

        submission.setVerdict("ACCEPTED");
        return repository.save(submission);
    }

    @Override
    public List<Submission> findByUser(Long userId) {
        return repository.findByUserId(userId);
    }
}
