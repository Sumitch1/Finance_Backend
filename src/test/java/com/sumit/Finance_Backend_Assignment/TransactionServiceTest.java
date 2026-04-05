package com.sumit.Finance_Backend_Assignment;
import com.sumit.Finance_Backend_Assignment.model.Transaction;
import com.sumit.Finance_Backend_Assignment.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static com.mongodb.assertions.Assertions.assertNotNull;

@SpringBootTest
class TransactionServiceTest {

    @Autowired
    private TransactionService service;

    @Test
    void testCreate() {
        Transaction t = new Transaction();
        t.setAmount(1000.0);
        t.setType("income");

        Transaction saved = service.create(t);

        assertNotNull(saved.getId());
    }
}
