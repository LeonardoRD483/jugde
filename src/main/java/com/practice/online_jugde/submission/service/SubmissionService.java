package com.practice.online_jugde.submission.service;

import com.practice.online_jugde.submission.model.Submission;

import java.util.List;

public interface SubmissionService {

    Submission submit(Submission submission);

    List<Submission> findByUser(Long userId);
}