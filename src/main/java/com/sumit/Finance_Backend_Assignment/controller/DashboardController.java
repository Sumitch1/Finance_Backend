package com.sumit.Finance_Backend_Assignment.controller;

import com.sumit.Finance_Backend_Assignment.Repository.TransactionRepository;
import com.sumit.Finance_Backend_Assignment.model.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final TransactionRepository repo;

    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    public Map<String, Double> summary() {

        List<Transaction> list = repo.findByDeletedFalse();

        double income = list.stream()
                .filter(t -> t.getType().equals("income"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        double expense = list.stream()
                .filter(t -> t.getType().equals("expense"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        Map<String, Double> res = new HashMap<>();
        res.put("total income", income);
        res.put("total expense", expense);
        res.put("total balance", income - expense);

        return res;
    }
}