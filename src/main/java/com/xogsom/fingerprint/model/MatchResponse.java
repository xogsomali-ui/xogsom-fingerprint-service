package com.xogsom.fingerprint.model;

public class MatchResponse {
    private boolean success;
    private boolean matched;
    private double score;
    private String message;

    public MatchResponse() {
    }

    public MatchResponse(boolean success, boolean matched, double score, String message) {
        this.success = success;
        this.matched = matched;
        this.score = score;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public boolean isMatched() {
        return matched;
    }

    public double getScore() {
        return score;
    }

    public String getMessage() {
        return message;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}