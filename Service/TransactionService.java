package com.parcialito.demo.Service;

import com.parcialito.demo.Messaging.TransactionEmailMessage;
import com.parcialito.demo.Messaging.TransactionEmailProducer;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionEmailProducer producer;

    public TransactionService(TransactionEmailProducer producer) {
        this.producer = producer;
    }

    public void confirmTransaction(String transactionId, Double amount) {
        String studentName = "Juan Daniel Vargas Pedraza";
        String studentEmail = "vargaspjuan@javeriana.edu.co";
        String studentId = "1193092502";

        TransactionEmailMessage message = new TransactionEmailMessage(
                transactionId,
                amount,
                studentName,
                studentEmail,
                studentId
        );

        System.out.println("[SERVICE] Confirmando transacción: " + transactionId);
        producer.sendTransactionEmail(message);
    }
}

