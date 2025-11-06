package com.example.bikestoreasync.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderMessage {
    private String id;
    private String customerName;
    private String product;
    private double amount;
    private PaymentStatus status;
    private int retryCount;
}