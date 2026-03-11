package com.rabbittai.sales_insight_automator.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Service
public class FileParserService {

    public String parse(MultipartFile file) throws Exception {

        BufferedReader reader =
                new BufferedReader(new InputStreamReader(file.getInputStream()));

        StringBuilder data = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            data.append(line).append("\n");
        }

        return data.toString();
    }
}
