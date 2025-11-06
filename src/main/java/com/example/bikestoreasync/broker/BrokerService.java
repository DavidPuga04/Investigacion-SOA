package com.example.bikestoreasync.broker;

import com.example.bikestoreasync.model.OrderMessage;
import org.springframework.stereotype.Service;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class BrokerService {

    private final BlockingQueue<OrderMessage> mainQueue = new LinkedBlockingQueue<>();
    private final BlockingQueue<OrderMessage> deadLetterQueue = new LinkedBlockingQueue<>();

    public void publish(OrderMessage message) {
        System.out.println("Publicando mensaje al broker: " + message.getId());
        mainQueue.offer(message);
    }

    public OrderMessage consume() throws InterruptedException {
        return mainQueue.take();
    }

    public void sendToDeadLetter(OrderMessage message) {
        System.out.println("Enviando a DLQ: " + message.getId());
        deadLetterQueue.offer(message);
    }
}