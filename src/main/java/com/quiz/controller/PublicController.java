package com.quiz.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class PublicController {

    private final com.quiz.service.QuizService quizService;

    @GetMapping
    public List<com.quiz.dto.response.QuizResponse> listQuizzes() {
        return quizService.getAllQuizzesWithoutAnswers();
    }

    @GetMapping("/{quizId}")
    public com.quiz.dto.response.QuizResponse getQuiz(@PathVariable Long quizId) {
        return quizService.getQuizWithoutAnswers(quizId);
    }

}
