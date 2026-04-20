package com.example.quiz.controller;

import com.example.quiz.model.QuizResultResponse;
import com.example.quiz.model.StudentQuizRequest;
import com.example.quiz.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/health")
    public String health() {
        return "Quiz API is running";
    }

    @PostMapping("/evaluate")
    public QuizResultResponse evaluateQuiz(@Valid @RequestBody StudentQuizRequest request) {
        return quizService.evaluateQuiz(request);
    }
}
