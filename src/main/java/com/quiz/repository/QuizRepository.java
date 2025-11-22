package com.quiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepository extends JpaRepository<com.quiz.entity.Quiz, Long> {
}
