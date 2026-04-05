package com.sumit.Finance_Backend_Assignment.service;
import com.sumit.Finance_Backend_Assignment.Repository.TransactionRepository;
import com.sumit.Finance_Backend_Assignment.model.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository repo;

    public Transaction create(Transaction t) {
        return repo.save(t);
    }

    public List<Transaction> getAll() {
        return repo.findByDeletedFalse();
    }
    public Transaction getById(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException(id));
    }

    public Transaction update(String id, Transaction t) {
        Transaction existing = repo.findById(id).orElseThrow();
        existing.setAmount(t.getAmount());
        return repo.save(existing);
    }
    public List<Transaction> search(String category, String type) {

        if (category != null && type != null) {
            return repo.findByCategoryAndType(category, type);
        } else if (category != null) {
            return repo.findByCategoryContainingIgnoreCase(category);
        } else if (type != null) {
            return repo.findByType(type);
        }

        return repo.findAll();
    }
    public Page<Transaction> getPaged(Pageable pageable) {
        return repo.findAll(pageable);
    }
    public void softDelete(String id) {
        Transaction t = repo.findById(id).orElseThrow();
        t.setDeleted(true);
        repo.save(t);
    }
}