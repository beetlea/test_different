package com.example.different_test.models;

public class TestResult {
    private String testName;
    private int maxScore;
    private int userScore;
    private String explanation;

    public TestResult(String testName, int maxScore, int userScore, String explanation) {
        this.testName = testName;
        this.maxScore = maxScore;
        this.userScore = userScore;
        this.explanation = explanation;
    }

    public String getTestName() {
        return testName;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public int getUserScore() {
        return userScore;
    }

    public String getExplanation() {
        return explanation;
    }

    public double getRating() {
        return Math.round((userScore / (double) maxScore) * 5.0 * 10.0) / 10.0;
    }
}