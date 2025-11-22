package com.quiz.dto.request;

import lombok.Data;

@Data
public class CreateQuizRequest {
    private String title;
    private String description;
}
