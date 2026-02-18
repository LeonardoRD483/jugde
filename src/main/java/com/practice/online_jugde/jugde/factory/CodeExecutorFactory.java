package com.practice.online_jugde.jugde.factory;

import com.practice.online_jugde.jugde.executor.CodeExecutor;
import com.practice.online_jugde.jugde.model.Language;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class CodeExecutorFactory {

    private final Map<Language, CodeExecutor> executors;

    public CodeExecutorFactory(List<CodeExecutor> executorList) {
        this.executors = executorList.stream()
                .collect(Collectors.toMap(
                        CodeExecutor::getLanguage,
                        e -> e
                ));
    }

    public CodeExecutor get(Language language) {
        return executors.get(language);
    }
}
