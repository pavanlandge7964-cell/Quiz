package com.example.quiz.service;

import com.example.quiz.model.QuestionAnswer;
import com.example.quiz.model.QuizResultResponse;
import com.example.quiz.model.StudentQuizRequest;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class QuizServiceTest {

    private final QuizService quizService = new QuizService();

    @Test
    void shouldCalculateGradeBasedOnPercentage() {
        StudentQuizRequest request = new StudentQuizRequest();
        request.setStudentName("Asha");
        request.setSubjectName("Java");

        QuestionAnswer answer1 = new QuestionAnswer();
        answer1.setQuestionNumber(1);
        answer1.setQuestionText("What is JVM?");
        answer1.setMaxMarks(10.0);
        answer1.setObtainedMarks(9.0);

        QuestionAnswer answer2 = new QuestionAnswer();
        answer2.setQuestionNumber(2);
        answer2.setQuestionText("Explain OOP concepts");
        answer2.setMaxMarks(10.0);
        answer2.setObtainedMarks(8.0);

        request.setAnswers(List.of(answer1, answer2));

        QuizResultResponse response = quizService.evaluateQuiz(request);

        assertEquals(20.0, response.getTotalMarks());
        assertEquals(17.0, response.getObtainedMarks());
        assertEquals(85.0, response.getPercentage());
        assertEquals("A", response.getGrade());
        assertEquals("Pass", response.getResult());
    }
}
