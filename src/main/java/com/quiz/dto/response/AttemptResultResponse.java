package com.quiz.dto.response;

import lombok.Data;

import java.util.Map;

@Data
public class AttemptResultResponse {
    private int score;
    private int totalQuestions;
    private Map<Long, Boolean> questionCorrectness;
}
