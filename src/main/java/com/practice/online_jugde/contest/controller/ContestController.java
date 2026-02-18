package com.practice.online_jugde.contest.controller;

import com.practice.online_jugde.contest.dto.ContestRequest;
import com.practice.online_jugde.contest.dto.ContestResponse;
import com.practice.online_jugde.contest.service.ContestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contests")
@RequiredArgsConstructor
public class ContestController {

    private final ContestService service;

    @PostMapping("/{adminId}")
    public ContestResponse create(@RequestBody ContestRequest request,
                                  @PathVariable Long adminId) {
        return service.create(request, adminId);
    }

    @PostMapping("/{contestId}/enroll/{userId}")
    public ContestResponse enroll(@PathVariable Long contestId,
                                  @PathVariable Long userId) {
        return service.enroll(contestId, userId);
    }

    @GetMapping
    public List<ContestResponse> findAll() {
        return service.findAll();
    }
}
