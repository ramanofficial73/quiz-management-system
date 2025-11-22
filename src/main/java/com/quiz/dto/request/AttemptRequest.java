package com.quiz.dto.request;

import lombok.Data;

import java.util.Map;

@Data
public class AttemptRequest {
    // key = questionId
    // value = optionId OR free text
    private Map<Long, String> answers;
}
