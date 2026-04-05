package com.sumit.Finance_Backend_Assignment.Repository;
import com.sumit.Finance_Backend_Assignment.model.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.*;
public interface TransactionRepository extends MongoRepository<Transaction, String> {

    List<Transaction> findByDeletedFalse();
    List<Transaction> findByCategoryContainingIgnoreCase(String category);
    List<Transaction> findByType(String type);
    List<Transaction> findByCategoryAndType(String category, String type);
    Optional<Transaction> findByIdAndDeletedFalse(String id);

}