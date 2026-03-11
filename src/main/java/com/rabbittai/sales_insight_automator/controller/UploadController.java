package com.rabbittai.sales_insight_automator.controller;

import com.rabbittai.sales_insight_automator.service.AIService;
import com.rabbittai.sales_insight_automator.service.EmailService;
import com.rabbittai.sales_insight_automator.service.FileParserService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class UploadController {

    private final FileParserService parser;
    private final AIService ai;
    private final EmailService email;

    public UploadController(FileParserService parser,
                            AIService ai,
                            EmailService email) {
        this.parser = parser;
        this.ai = ai;
        this.email = email;
    }

    @PostMapping(value = "/analyze", consumes = "multipart/form-data")
    public String analyze(
            @RequestParam("file") MultipartFile file,
            @RequestParam("email") String emailId
    ) throws Exception {

        // Parse uploaded CSV file
        String data = parser.parse(file);

        // Generate AI summary
        String summary = ai.generateSummary(data);

        // Try sending email but don't crash if SMTP fails
        try {
            email.send(emailId, summary);
        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }

        return "Sales summary generated successfully";
    }
}