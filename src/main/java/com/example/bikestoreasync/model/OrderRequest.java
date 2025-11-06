package com.example.bikestoreasync.model;

import lombok.Data;

@Data
public class OrderRequest {
    private String customerName;
    private String product;
    private double amount;
}
