package com.sbab.transactionsclassification.api.controller;

import com.sbab.transactionsclassification.api.model.Transaction;
import com.sbab.transactionsclassification.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
public class TransactionController {

    @Autowired
    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping("/transactions")
    public List<Transaction> getClassifiedTransactions(
            @RequestParam String startDate,
            @RequestParam String endDate) throws IOException {
        return service.getClassifiedTransactions(startDate, endDate);
    }
}
