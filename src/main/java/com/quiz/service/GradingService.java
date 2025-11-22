package com.quiz.service;

import org.springframework.stereotype.Service;

@Service
public class GradingService {

    public boolean isCorrect(
            com.quiz.entity.Question q, Long selectedOption, String textAnswer) {

        switch (q.getType()) {

            case MCQ:
            case TRUE_FALSE:
                return q.getOptions().stream()
                        .filter(com.quiz.entity.Option::isCorrect)
                        .findFirst()
                        .map(op -> op.getId().equals(selectedOption))
                        .orElse(false);

            case TEXT:
                com.quiz.entity.Option correctOp = q.getOptions().stream()
                        .filter(com.quiz.entity.Option::isCorrect)
                        .findFirst().orElse(null);

                if (correctOp == null) return false;
                return textAnswer != null &&
                        textAnswer.trim().equalsIgnoreCase(correctOp.getText().trim());
        }
        return false;
    }
}
