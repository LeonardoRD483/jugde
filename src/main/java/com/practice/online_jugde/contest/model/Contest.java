package com.practice.online_jugde.contest.model;


import com.practice.online_jugde.problem.model.Problem;
import com.practice.online_jugde.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Lob
    private String description;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    @ManyToMany
    @JoinTable(name = "contest_admins")
    private Set<User> administrators = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "contest_participants")
    private Set<User> participants = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "contest_problems")
    private Set<Problem> problems = new HashSet<>();
}
