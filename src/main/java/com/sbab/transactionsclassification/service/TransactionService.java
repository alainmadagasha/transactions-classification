package com.sbab.transactionsclassification.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sbab.transactionsclassification.api.model.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    @Autowired
    private ExternalClassificationService classificationService;

    @Autowired
    private ExternalTransactionService externalTransactionService;

    public TransactionService() {
    }

    public List<Transaction> getClassifiedTransactions(String startDate, String endDate) throws IOException {
        List<Transaction> transactions = findByDateBetween(startDate, endDate);

        transactions.forEach(tx -> {
            try {
                tx.setClassification(classify(tx.getRecipientId()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        return transactions;
    }

    private String classify(Long recipientId) throws IOException {
        if (recipientId == null) {
            return "UNKNOWN"; // Handling null case if no recipient ID is present
        }
        return loadClassificationData().getOrDefault(recipientId, "UNKNOWN");
    }

    private Map<Long, String> loadClassificationData() throws IOException {
        String classificationServiceResponse = classificationService.fetchClassifications();
        ObjectMapper mapper = new ObjectMapper();
        TypeReference<Map<Long, String>> typeRef = new TypeReference<Map<Long, String>>() {};
        return mapper.readValue(classificationServiceResponse, typeRef);

    }

    private List<Transaction> findByDateBetween(String startDate, String endDate) throws IOException {
        return loadTransactions().stream()
                .filter(transaction -> transaction.getDate().compareTo(startDate) >= 0 &&
                        transaction.getDate().compareTo(endDate) <= 0)
                .collect(Collectors.toList());
    }

    private List<Transaction> loadTransactions() throws IOException {
        String TransactionServiceResponse = externalTransactionService.fetchTransactions();
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(TransactionServiceResponse, new TypeReference<List<Transaction>>(){});
    }
}
