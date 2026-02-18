package com.practice.online_jugde.contest.repository;


import com.practice.online_jugde.contest.model.Contest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContestRepository extends JpaRepository<Contest, Long> {
}
