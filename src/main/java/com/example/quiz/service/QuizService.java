package com.example.quiz.service;

import com.example.quiz.model.QuestionAnswer;
import com.example.quiz.model.QuestionResult;
import com.example.quiz.model.QuizResultResponse;
import com.example.quiz.model.StudentQuizRequest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@Service
public class QuizService {

    public QuizResultResponse evaluateQuiz(StudentQuizRequest request) {
        double totalMarks = 0.0;
        double obtainedMarks = 0.0;
        List<QuestionResult> questionResults = new ArrayList<>();

        for (QuestionAnswer answer : request.getAnswers()) {
            validateMarks(answer);

            totalMarks += answer.getMaxMarks();
            obtainedMarks += answer.getObtainedMarks();

            QuestionResult questionResult = new QuestionResult();
            questionResult.setQuestionNumber(answer.getQuestionNumber());
            questionResult.setQuestionText(answer.getQuestionText());
            questionResult.setMaxMarks(scale(answer.getMaxMarks()));
            questionResult.setObtainedMarks(scale(answer.getObtainedMarks()));
            questionResult.setStatus(answer.getObtainedMarks().equals(answer.getMaxMarks()) ? "Full Marks" : "Evaluated");
            questionResults.add(questionResult);
        }

        double percentage = totalMarks == 0 ? 0.0 : (obtainedMarks / totalMarks) * 100.0;

        QuizResultResponse response = new QuizResultResponse();
        response.setStudentName(request.getStudentName());
        response.setSubjectName(request.getSubjectName());
        response.setTotalQuestions(request.getAnswers().size());
        response.setTotalMarks(scale(totalMarks));
        response.setObtainedMarks(scale(obtainedMarks));
        response.setPercentage(scale(percentage));
        response.setGrade(findGrade(percentage));
        response.setResult(percentage >= 50 ? "Pass" : "Fail");
        response.setQuestionResults(questionResults);
        return response;
    }

    private void validateMarks(QuestionAnswer answer) {
        if (answer.getObtainedMarks() > answer.getMaxMarks()) {
            throw new ResponseStatusException(
                    BAD_REQUEST,
                    "Obtained marks cannot be greater than maximum marks for question " + answer.getQuestionNumber()
            );
        }
    }

    private String findGrade(double percentage) {
        if (percentage >= 90) {
            return "A+";
        }
        if (percentage >= 80) {
            return "A";
        }
        if (percentage >= 70) {
            return "B";
        }
        if (percentage >= 60) {
            return "C";
        }
        if (percentage >= 50) {
            return "D";
        }
        return "F";
    }

    private double scale(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }
}
