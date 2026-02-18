package com.practice.online_jugde.problem.repository;


import com.practice.online_jugde.problem.model.Problem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProblemRepository extends JpaRepository<Problem, Long> {}
