package com.practice.online_jugde.contest.service;


import com.practice.online_jugde.contest.dto.ContestRequest;
import com.practice.online_jugde.contest.dto.ContestResponse;

import java.util.List;

public interface ContestService {

    ContestResponse create(ContestRequest request, Long adminId);

    ContestResponse enroll(Long contestId, Long userId);

    List<ContestResponse> findAll();
}
