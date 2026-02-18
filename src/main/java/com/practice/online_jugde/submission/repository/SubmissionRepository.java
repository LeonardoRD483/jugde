package com.practice.online_jugde.submission.repository;

import com.practice.online_jugde.submission.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByUserId(Long userId);

    List<Submission> findByProblemId(Long problemId);
}
