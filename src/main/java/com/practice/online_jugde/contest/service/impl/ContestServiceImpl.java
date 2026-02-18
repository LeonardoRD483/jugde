package com.practice.online_jugde.contest.service.impl;

import com.practice.online_jugde.contest.dto.ContestRequest;
import com.practice.online_jugde.contest.dto.ContestResponse;
import com.practice.online_jugde.contest.model.Contest;
import com.practice.online_jugde.contest.repository.ContestRepository;
import com.practice.online_jugde.contest.service.ContestService;
import com.practice.online_jugde.shared.exception.NotFoundException;
import com.practice.online_jugde.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContestServiceImpl implements ContestService {

    private final ContestRepository repository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public ContestResponse create(ContestRequest request, Long adminId) {

        var admin = userRepository.findById(adminId)
                .orElseThrow(() -> new NotFoundException("Admin not found"));

        Contest contest = Contest.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();

        contest.getAdministrators().add(admin);

        return toResponse(repository.save(contest));
    }

    @Override
    @Transactional
    public ContestResponse enroll(Long contestId, Long userId) {

        var contest = repository.findById(contestId)
                .orElseThrow(() -> new NotFoundException("Contest not found"));

        var user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        contest.getParticipants().add(user);

        return toResponse(contest);
    }

    @Override
    public List<ContestResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ContestResponse toResponse(Contest contest) {
        return new ContestResponse(
                contest.getId(),
                contest.getTitle(),
                contest.getDescription(),
                contest.getStartTime(),
                contest.getEndTime()
        );
    }
}
