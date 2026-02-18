package com.practice.online_jugde.jugde.executor;


import com.practice.online_jugde.jugde.model.Language;
import com.practice.online_jugde.jugde.service.JudgeResult;

public interface CodeExecutor {

    Language getLanguage();

    JudgeResult execute(String sourceCode, String input);
}
