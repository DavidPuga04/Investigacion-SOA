package com.example.bikestoreasync.controller;

import com.example.bikestoreasync.broker.BrokerService;
import com.example.bikestoreasync.model.OrderMessage;
import com.example.bikestoreasync.model.OrderRequest;
import com.example.bikestoreasync.model.PaymentStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final BrokerService brokerService;

    public OrderController(BrokerService brokerService) {
        this.brokerService = brokerService;
    }

    @PostMapping
    public String createOrder(@RequestBody OrderRequest request) {
        OrderMessage message = new OrderMessage(
                UUID.randomUUID().toString(),
                request.getCustomerName(),
                request.getProduct(),
                request.getAmount(),
                PaymentStatus.PENDING,
                0
        );

        brokerService.publish(message);
        return "Orden recibida y enviada al broker con ID: " + message.getId();
    }
}
