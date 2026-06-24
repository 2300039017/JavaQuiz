package com.quiz.JavaQuizApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.quiz.JavaQuizApp.dto.AnswerRequest;
import com.quiz.JavaQuizApp.dto.AnswerResponse;
import com.quiz.JavaQuizApp.entity.Question;
import com.quiz.JavaQuizApp.service.QuestionService;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    @Autowired
    private QuestionService service;

    @PostMapping
    public Question addQuestion(@RequestBody Question question) {
        return service.addQuestion(question);
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return service.getAllQuestions();
    }

    @GetMapping("/topic/{topic}")
    public List<Question> getQuestionsByTopic(@PathVariable String topic) {
        return service.getQuestionsByTopic(topic);
    }

    @PostMapping("/submit")
    public AnswerResponse submitAnswer(@RequestBody AnswerRequest request) {

        return service.checkAnswer(
                request.getQuestionId(),
                request.getUserAnswer()
        );
    }
}