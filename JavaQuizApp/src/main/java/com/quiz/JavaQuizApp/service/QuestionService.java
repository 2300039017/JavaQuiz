package com.quiz.JavaQuizApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quiz.JavaQuizApp.dto.AnswerResponse;
import com.quiz.JavaQuizApp.entity.Question;
import com.quiz.JavaQuizApp.repository.QuestionRepository;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository repository;

    public Question addQuestion(Question question) {
        return repository.save(question);
    }

    public List<Question> getAllQuestions() {
        return repository.findAll();
    }

    public List<Question> getQuestionsByTopic(String topic) {
        return repository.findByTopic(topic);
    }
    

    public AnswerResponse checkAnswer(Long questionId, String userAnswer) {

        Question question = repository.findById(questionId).orElse(null);

        AnswerResponse response = new AnswerResponse();

        if (question == null) {
            response.setCorrect(false);
            response.setExplanation("Question not found");
            return response;
        }

        if (question.getCorrectAnswer().equalsIgnoreCase(userAnswer)) {

            response.setCorrect(true);
            response.setCorrectAnswer(question.getCorrectAnswer());
            response.setExplanation(question.getCorrectExplanation());

        } else {

            response.setCorrect(false);
            response.setCorrectAnswer(question.getCorrectAnswer());
            response.setExplanation(question.getWrongExplanation());
        }

        return response;
    }
}