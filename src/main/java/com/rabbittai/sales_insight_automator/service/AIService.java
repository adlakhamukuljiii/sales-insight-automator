package com.rabbittai.sales_insight_automator.service;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    public String generateSummary(String data) {

        return "Sales Summary:\n" +
                "Electronics performed best.\n" +
                "North region generated highest revenue.\n" +
                "Recommendation: Increase electronics inventory.";
    }
}