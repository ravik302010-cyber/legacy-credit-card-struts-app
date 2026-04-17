package com.bank.card.service;

import java.util.HashMap;
import java.util.Map;

public class CardService {

    public Map<String, String> getCardSummary(String customerId) {
        Map<String, String> summary = new HashMap<>();

        summary.put("customerId", customerId);
        summary.put("cardNumber", "XXXX-XXXX-XXXX-4567");
        summary.put("cardType", "VISA Platinum");
        summary.put("creditLimit", "500000");
        summary.put("availableCredit", "380000");
        summary.put("outstanding", "120000");
        summary.put("minimumDue", "10000");
        summary.put("dueDate", "25-Apr-2026");
        summary.put("rewardPoints", "4500");

        return summary;
    }

    public String makePayment(String customerId, double amount) {
        return "Payment of INR " + amount
                + " has been successfully processed for customer "
                + customerId;
    }

    public String blockCard(String customerId) {
        return "Credit card for customer "
                + customerId
                + " has been blocked successfully";
    }
}