package com.medicalstore.model;

public class Feedback {
    private String feedbackId;
    private String userId;
    private int rating;
    private String category;
    private String comment;
    private String date;

    public Feedback() {
    }

    public Feedback(String feedbackId, String userId, int rating, String category, String comment, String date) {
        this.feedbackId = feedbackId;
        this.userId = userId;
        this.rating = rating;
        this.category = category;
        this.comment = comment;
        this.date = date;
    }

    public String getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(String feedbackId) {
        this.feedbackId = feedbackId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}