package com.sbab.transactionsclassification.service;

import com.sbab.transactionsclassification.api.model.Transaction;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    private TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public List<Transaction> getClassifiedTransactions(String startDate, String endDate) {
        List<Transaction> transactions = repository.findByDateBetween(startDate, endDate);

        transactions.forEach(tx -> tx.setClassification(classify(tx.getRecipientId())));
        return transactions;
    }

    private String classify(Long recipientId) {
        if (recipientId == null) {
            return "UNKNOWN"; // Handling null case if no recipient ID is present
        }
        return loadClassificationData().getOrDefault(recipientId, "UNKNOWN");
    }

    private Map<Long, String> loadClassificationData() {
        Map<Long, String> map = new HashMap<>();
        map.put(241918475L, "UNKNOWN");
        map.put(373685732L, "HOUSEHOLD");
        map.put(382831859L, "FOOD");
        map.put(207177053L, "TRANSPORT");
        map.put(312163581L, "TRANSPORT");
        map.put(299492849L, "ENTERTAINMENT");
        map.put(343018971L, "UNKNOWN");
        map.put(136622415L, "ENTERTAINMENT");
        map.put(455654468L, "TRANSPORT");
        map.put(232543950L, "HOUSEHOLD");
        map.put(483132382L, "FOOD");
        map.put(101528318L, "FOOD");
        map.put(277565406L, "UNKNOWN");
        map.put(386227933L, "HOUSEHOLD");
        map.put(261257642L, "FOOD");
        map.put(196834595L, "ENTERTAINMENT");
        map.put(146048619L, "HOUSEHOLD");
        return map;
    }
}
