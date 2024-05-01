package com.sbab.transactionsclassification.service;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

@Component
public class ExternalClassificationService {

    public String fetchClassifications() throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("classification-service.json");
        if (inputStream == null) {
            throw new IOException("Cannot find resource 'transaction-service.json'");
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            return reader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new IOException("Failed to read transaction data", e);
        }
    }
}
