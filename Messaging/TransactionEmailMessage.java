package com.parcialito.demo.Messaging;

import java.io.Serializable;

public class TransactionEmailMessage implements Serializable {

    private String transactionId;
    private Double amount;

    private String studentName;
    private String studentEmail;
    private String studentId;

    public TransactionEmailMessage() {
    }

    public TransactionEmailMessage(String transactionId, Double amount,
                                   String studentName, String studentEmail, String studentId) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.studentId = studentId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
}
