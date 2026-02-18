package com.practice.online_jugde.submission.model;

import com.practice.online_jugde.jugde.model.Language;
import com.practice.online_jugde.problem.model.Problem;
import com.practice.online_jugde.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Submission {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Problem problem;

    @Enumerated(EnumType.STRING)
    private Language language;

    @Lob
    private String sourceCode;

    private String verdict;

    private LocalDateTime submittedAt;
}
