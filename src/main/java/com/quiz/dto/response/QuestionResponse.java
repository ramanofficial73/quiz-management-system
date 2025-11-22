package com.quiz.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class QuestionResponse {
    private Long id;
    private String text;
    private com.quiz.entity.QuestionType type;
    private Integer position;
    private List<OptionResponse> options;

    @Data
    public static class OptionResponse {
        private Long id;
        private String text;
        private Boolean isCorrect;
    }
}
