package com.practice.online_jugde.jugde.executor;

import com.practice.online_jugde.jugde.model.Language;
import com.practice.online_jugde.jugde.service.JudgeResult;
import org.springframework.stereotype.Component;

@Component
public class JavaExecutor implements CodeExecutor {

    @Override
    public Language getLanguage() {
        return Language.JAVA;
    }

    @Override
    public JudgeResult execute(String sourceCode, String input) {

        // Simulación de ejecución

        return new JudgeResult(true, input);
    }
}
