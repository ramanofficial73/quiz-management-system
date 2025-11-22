package com.quiz.service;

import com.quiz.entity.Option;
import com.quiz.entity.Question;
import com.quiz.entity.Quiz;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final com.quiz.repository.QuizRepository quizRepo;

    public com.quiz.dto.response.QuizResponse createQuiz(com.quiz.dto.request.CreateQuizRequest req) {
        Quiz quiz = new Quiz();
        quiz.setTitle(req.getTitle());
        quiz.setDescription(req.getDescription());
        quizRepo.save(quiz);
        return mapQuiz(quiz, true);
    }

    public com.quiz.dto.response.QuizResponse addQuestion(
            Long quizId, com.quiz.dto.request.CreateQuestionRequest req) {
        Quiz quiz = quizRepo.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        Question q = new Question();
        q.setQuiz(quiz);
        q.setText(req.getText());
        q.setPosition(req.getPosition());
        q.setType(req.getType());

        List<Option> options = new ArrayList<>();
        if (req.getOptions() != null) {
            for (com.quiz.dto.request.CreateQuestionRequest.OptionData od : req.getOptions()) {
                Option op = new Option();
                op.setQuestion(q);
                op.setText(od.getText());
                op.setCorrect(od.isCorrect());
                options.add(op);
            }
        }
        q.setOptions(options);

        quiz.getQuestions().add(q);
        quizRepo.save(quiz);

        return mapQuiz(quiz, true);
    }

    public List<com.quiz.dto.response.QuizResponse> getAllQuizzes() {
        return quizRepo.findAll().stream()
                .map(q -> mapQuiz(q, true))
                .collect(Collectors.toList());
    }

    public List<com.quiz.dto.response.QuizResponse> getAllQuizzesWithoutAnswers() {
        return quizRepo.findAll().stream()
                .map(q -> mapQuiz(q, true))
                .collect(Collectors.toList());
    }

    public com.quiz.dto.response.QuizResponse getQuizWithoutAnswers(Long id) {
        Quiz quiz = quizRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
        return mapQuiz(quiz, true);
    }

    // Map quiz to DTO
    private com.quiz.dto.response.QuizResponse mapQuiz(Quiz quiz, boolean includeCorrectAnswers) {
        com.quiz.dto.response.QuizResponse dto = new com.quiz.dto.response.QuizResponse();
        dto.setId(quiz.getId());
        dto.setTitle(quiz.getTitle());
        dto.setDescription(quiz.getDescription());

        List<com.quiz.dto.response.QuestionResponse> qList = quiz.getQuestions() == null ? new ArrayList<>() :
                quiz.getQuestions().stream()
                        .sorted(Comparator.comparing(Question::getPosition))
                        .map(q -> mapQuestion(q, includeCorrectAnswers))
                        .collect(Collectors.toList());

        dto.setQuestions(qList);
        return dto;
    }

    private com.quiz.dto.response.QuestionResponse mapQuestion(Question q, boolean includeCorrect) {
        com.quiz.dto.response.QuestionResponse dto = new com.quiz.dto.response.QuestionResponse();
        dto.setId(q.getId());
        dto.setText(q.getText());
        dto.setType(q.getType());
        dto.setPosition(q.getPosition());

        if (q.getOptions() != null) {
            dto.setOptions(q.getOptions().stream().map(op -> {
                com.quiz.dto.response.QuestionResponse.OptionResponse o = new com.quiz.dto.response.QuestionResponse.OptionResponse();
                o.setId(op.getId());
                o.setText(op.getText());
                o.setIsCorrect(includeCorrect ? op.isCorrect() : null);
                return o;
            }).collect(Collectors.toList()));
        }
        return dto;
    }
}
