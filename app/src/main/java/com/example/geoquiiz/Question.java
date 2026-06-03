package com.example.geoquiiz;

public class Question {
    private int testResultId;
    private boolean isCorrect;
    private boolean isAnswered;

    public Question(int testResultId, boolean isCorrect) {
        this.testResultId = testResultId;
        this.isCorrect = isCorrect;
        this.isAnswered = false;
    }

    public int getTestResultId() { return testResultId; }
    public void setTestResultId(int testResultId) { this.testResultId = testResultId; }

    public boolean getIsCorrect() { return isCorrect; }
    public void setIsCorrect(boolean isCorrect) { this.isCorrect = isCorrect; }

    public boolean isAnswered() { return isAnswered; }
    public void setAnswered(boolean answered) { isAnswered = answered; }
}