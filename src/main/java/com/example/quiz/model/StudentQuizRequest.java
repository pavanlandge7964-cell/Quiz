package com.example.quiz.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class StudentQuizRequest {

    @NotBlank(message = "Student name is required")
    private String studentName;

    @NotBlank(message = "Subject name is required")
    private String subjectName;

    @Valid
    @NotEmpty(message = "At least one answer is required")
    private List<QuestionAnswer> answers;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public List<QuestionAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<QuestionAnswer> answers) {
        this.answers = answers;
    }
}
