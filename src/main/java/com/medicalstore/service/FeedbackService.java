package com.medicalstore.service;

import com.medicalstore.model.Feedback;
import com.medicalstore.util.FileUtil;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FeedbackService {

    private final String feedbackFile;

    public FeedbackService(String feedbackFile) {
        this.feedbackFile = feedbackFile;
    }

    public void addFeedback(Feedback feedback) {
        String data = feedback.getFeedbackId() + "," +
                feedback.getUserId() + "," +
                feedback.getRating() + "," +
                feedback.getCategory() + "," +
                feedback.getComment() + "," +
                feedback.getDate();

        FileUtil.appendToFile(feedbackFile, data);
    }

    public String generateFeedbackId() {
        List<Feedback> feedbacks = getAllFeedbacks();

        int max = 0;

        for (Feedback feedback : feedbacks) {
            String id = feedback.getFeedbackId();

            if (id != null && id.matches("F\\d+")) {
                try {
                    int number = Integer.parseInt(id.substring(1));

                    if (number > max) {
                        max = number;
                    }
                } catch (NumberFormatException e) {
                    // ignore invalid IDs
                }
            }
        }

        return String.format("F%03d", max + 1);
    }

    public List<Feedback> getAllFeedbacks() {
        List<Feedback> feedbacks = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(feedbackFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 6);

                if (parts.length == 6) {
                    feedbacks.add(new Feedback(
                            parts[0],
                            parts[1],
                            Integer.parseInt(parts[2]),
                            parts[3],
                            parts[4],
                            parts[5]
                    ));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading feedbacks: " + e.getMessage());
        }

        return feedbacks;
    }

    public boolean updateFeedback(String feedbackId, int newRating, String newCategory, String newComment) {
        List<Feedback> feedbacks = getAllFeedbacks();
        List<String> updatedLines = new ArrayList<>();
        boolean updated = false;

        for (Feedback feedback : feedbacks) {
            if (feedback.getFeedbackId().equals(feedbackId)) {
                feedback.setRating(newRating);
                feedback.setCategory(newCategory);
                feedback.setComment(newComment);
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
            FileUtil.writeAllLines(feedbackFile, updatedLines);
        }

        return updated;
    }

    public boolean deleteFeedback(String feedbackId) {
        List<Feedback> feedbacks = getAllFeedbacks();
        List<String> updatedLines = new ArrayList<>();
        boolean deleted = false;

        for (Feedback feedback : feedbacks) {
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
            FileUtil.writeAllLines(feedbackFile, updatedLines);
        }

        return deleted;
    }

    public Feedback getFeedbackById(String feedbackId) {
        for (Feedback feedback : getAllFeedbacks()) {
            if (feedback.getFeedbackId().equals(feedbackId)) {
                return feedback;
            }
        }
        return null;
    }


}