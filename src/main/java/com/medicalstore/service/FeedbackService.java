package com.medicalstore.service;

import com.medicalstore.model.Feedback;
import com.medicalstore.util.FileUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FeedbackService {

    private static final String FEEDBACK_FILE = "src/main/resources/data/feedbacks.txt";

    public void addFeedback(Feedback feedback) {
        String data = feedback.getFeedbackId() + "," +
                feedback.getUserId() + "," +
                feedback.getRating() + "," +
                feedback.getCategory() + "," +
                feedback.getComment() + "," +
                feedback.getDate();

        FileUtil.appendToFile(FEEDBACK_FILE, data);
        System.out.println("Feedback added successfully.");
    }

    public List<Feedback> getAllFeedbacks() {
        List<Feedback> feedbackList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FEEDBACK_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 6);

                if (parts.length == 6) {
                    Feedback feedback = new Feedback(
                            parts[0],
                            parts[1],
                            Integer.parseInt(parts[2]),
                            parts[3],
                            parts[4],
                            parts[5]
                    );
                    feedbackList.add(feedback);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading feedbacks: " + e.getMessage());
        }

        return feedbackList;
    }

    public Feedback getFeedbackById(String feedbackId) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FEEDBACK_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 6);

                if (parts.length == 6 && parts[0].equals(feedbackId)) {
                    return new Feedback(
                            parts[0],
                            parts[1],
                            Integer.parseInt(parts[2]),
                            parts[3],
                            parts[4],
                            parts[5]
                    );
                }
            }
        } catch (IOException e) {
            System.out.println("Error searching feedback: " + e.getMessage());
        }

        return null;
    }

    public boolean updateFeedback(String feedbackId, int newRating, String newCategory, String newComment, String newDate) {
        List<Feedback> feedbackList = getAllFeedbacks();
        List<String> updatedLines = new ArrayList<>();
        boolean updated = false;

        for (Feedback feedback : feedbackList) {
            if (feedback.getFeedbackId().equals(feedbackId)) {
                feedback.setRating(newRating);
                feedback.setCategory(newCategory);
                feedback.setComment(newComment);
                feedback.setDate(newDate);
                updated = true;
            }

            String line = feedback.getFeedbackId() + "," +
                    feedback.getUserId() + "," +
                    feedback.getRating() + "," +
                    feedback.getCategory() + "," +
                    feedback.getComment() + "," +
                    feedback.getDate();

            updatedLines.add(line);
        }

        if (updated) {
            FileUtil.writeAllLines(FEEDBACK_FILE, updatedLines);
        }

        return updated;
    }

    public boolean deleteFeedback(String feedbackId) {
        List<Feedback> feedbackList = getAllFeedbacks();
        List<String> updatedLines = new ArrayList<>();
        boolean deleted = false;

        for (Feedback feedback : feedbackList) {
            if (feedback.getFeedbackId().equals(feedbackId)) {
                deleted = true;
                continue;
            }

            String line = feedback.getFeedbackId() + "," +
                    feedback.getUserId() + "," +
                    feedback.getRating() + "," +
                    feedback.getCategory() + "," +
                    feedback.getComment() + "," +
                    feedback.getDate();

            updatedLines.add(line);
        }

        if (deleted) {
            FileUtil.writeAllLines(FEEDBACK_FILE, updatedLines);
        }

        return deleted;
    }
}