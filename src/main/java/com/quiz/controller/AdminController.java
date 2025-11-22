package com.quiz.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final com.quiz.service.QuizService quizService;

    @PostMapping("/quizzes")
    public com.quiz.dto.response.QuizResponse createQuiz(
            @RequestBody com.quiz.dto.request.CreateQuizRequest request) {
        return quizService.createQuiz(request);
    }

    @PostMapping("/quizzes/{quizId}/questions")
    public com.quiz.dto.response.QuizResponse addQuestion(
            @PathVariable Long quizId,
            @RequestBody com.quiz.dto.request.CreateQuestionRequest request) {
        return quizService.addQuestion(quizId, request);
    }

    @GetMapping("/quizzes")
    public List<com.quiz.dto.response.QuizResponse> listQuizzes() {
        return quizService.getAllQuizzes();
    }
}
