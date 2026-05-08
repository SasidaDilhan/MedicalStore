package com.medicalstore.service;

import com.medicalstore.model.Feedback;
import com.medicalstore.model.Medicine;
import com.medicalstore.model.Order;

import java.util.List;

public class ReportService {

    private final ProductService productService;
    private final OrderService orderService;
    private final FeedbackService feedbackService;

    public ReportService(String productFile, String orderFile, String feedbackFile) {
        this.productService = new ProductService(productFile);
        this.orderService = new OrderService(orderFile);
        this.feedbackService = new FeedbackService(feedbackFile);
    }

    public int getTotalMedicines() {
        return productService.getAllMedicines().size();
    }

    public int getTotalOrders() {
        return orderService.getAllOrders().size();
    }

    public int getTotalFeedbacks() {
        return feedbackService.getAllFeedbacks().size();
    }

    public double getTotalRevenue() {
        double total = 0;

        for (Order order : orderService.getAllOrders()) {
            total += order.getTotalPrice();
        }

        return total;
    }

    public double getAverageFeedbackRating() {
        List<Feedback> feedbacks = feedbackService.getAllFeedbacks();

        if (feedbacks.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (Feedback feedback : feedbacks) {
            total += feedback.getRating();
        }

        return (double) total / feedbacks.size();
    }

    public int getLowStockCount(int threshold) {
        int count = 0;

        for (Medicine medicine : productService.getAllMedicines()) {
            if (medicine.getStock() <= threshold) {
                count++;
            }
        }

        return count;
    }
}