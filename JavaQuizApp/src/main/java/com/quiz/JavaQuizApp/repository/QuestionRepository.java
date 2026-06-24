package com.quiz.JavaQuizApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quiz.JavaQuizApp.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByTopic(String topic);

}