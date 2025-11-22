package com.quiz.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class CreateQuestionRequest {
    private String text;
    private com.quiz.entity.QuestionType type;
    private Integer position;
    private List<OptionData> options;

    @Data
    public static class OptionData {
        private String text;
        private boolean correct;
    }
}
