package com.sbab.transactionsclassification.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sbab.transactionsclassification.api.model.Transaction;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class TransactionRepository {

    private List<Transaction> transactions = new ArrayList<>();


    public TransactionRepository() {
        transactions = loadTransactions();
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }

    public List<Transaction> findByDateBetween(String startDate, String endDate) {
        return transactions.stream()
                .filter(transaction -> transaction.getDate().compareTo(startDate) >= 0 &&
                        transaction.getDate().compareTo(endDate) <= 0)
                .collect(Collectors.toList());
    }

    public List<Transaction> loadTransactions() {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("transaction-service.json")) {
            if (is == null) {
                throw new IllegalArgumentException("file not found!");
            } else {
                return mapper.readValue(is, new TypeReference<List<Transaction>>(){});
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
