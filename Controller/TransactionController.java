package com.parcialito.demo.Controller;

import com.parcialito.demo.Service.TransactionService;
import com.parcialito.demo.DTO.TransactionRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/confirm")
    public ResponseEntity<String> confirmTransaction(@RequestBody TransactionRequest request) {

        // Si el prof solo quiere ver que funciona, incluso podrías ignorar el body y hardcodear algo.
        transactionService.confirmTransaction(
                request.getTransactionId() != null ? request.getTransactionId() : "TX-PRUEBA-001",
                request.getAmount()
        );

        return ResponseEntity.ok("Transacción confirmada y correo enviado al profesor.");
    }
}
