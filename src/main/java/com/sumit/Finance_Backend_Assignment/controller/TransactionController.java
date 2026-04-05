package com.sumit.Finance_Backend_Assignment.controller;

import com.sumit.Finance_Backend_Assignment.config.RateLimitConfig;
import com.sumit.Finance_Backend_Assignment.model.Transaction;
import com.sumit.Finance_Backend_Assignment.service.TransactionService;
import io.github.bucket4j.Bucket;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;
    private final Bucket bucket = RateLimitConfig.createBucket();

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Transaction create(@Valid @RequestBody Transaction t) {
        return service.create(t);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public Transaction getById(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public List<Transaction> getAll() {
        if (bucket.tryConsume(1)) {
            return service.getAll();
        } else {
            throw new RuntimeException("Too many requests!");
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Transaction update(@PathVariable String id, @RequestBody Transaction t) {
        return service.update(id, t);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable String id) {
        service.softDelete(id);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public List<Transaction> search(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String type) {
        return service.search(category, type);
    }

    @GetMapping("/paged")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public Page<Transaction> getPaged(Pageable pageable) {
        return service.getPaged(pageable);
    }
}