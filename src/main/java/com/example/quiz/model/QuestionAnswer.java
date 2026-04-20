package com.example.quiz.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class QuestionAnswer {

    @NotNull(message = "Question number is required")
    private Integer questionNumber;

    @NotBlank(message = "Question text is required")
    private String questionText;

    @NotNull(message = "Maximum marks are required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Maximum marks must be greater than 0")
    private Double maxMarks;

    @NotNull(message = "Obtained marks are required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Obtained marks cannot be negative")
    private Double obtainedMarks;

    public Integer getQuestionNumber() {
        return questionNumber;
    }

    public void setQuestionNumber(Integer questionNumber) {
        this.questionNumber = questionNumber;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public Double getMaxMarks() {
        return maxMarks;
    }

    public void setMaxMarks(Double maxMarks) {
        this.maxMarks = maxMarks;
    }

    public Double getObtainedMarks() {
        return obtainedMarks;
    }

    public void setObtainedMarks(Double obtainedMarks) {
        this.obtainedMarks = obtainedMarks;
    }
}
