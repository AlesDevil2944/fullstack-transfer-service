package com.example.transferservice;

import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController // Tells Spring this class will handle web requests
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    // This class just helps us receive the data from the frontend
    public static class TransferRequest {
        public Long fromAccountId;
        public Long toAccountId;
        public BigDecimal amount;
    }

    @PostMapping("/transfer") // Listens for POST requests at the /transfer URL
    public void transferMoney(@RequestBody TransferRequest request) {
        transferService.transferMoney(
            request.fromAccountId,
            request.toAccountId,
            request.amount
        );
    }
}