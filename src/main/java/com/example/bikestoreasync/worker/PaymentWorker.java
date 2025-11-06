package com.example.bikestoreasync.worker;

import com.example.bikestoreasync.broker.BrokerService;
import com.example.bikestoreasync.model.OrderMessage;
import com.example.bikestoreasync.model.PaymentStatus;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class PaymentWorker {

    private final BrokerService broker;
    private final Random random = new Random();

    public PaymentWorker(BrokerService broker) {
        this.broker = broker;
    }

    @PostConstruct
    public void start() {
        Thread worker = new Thread(this::process);
        worker.setDaemon(true);
        worker.start();
        System.out.println("PaymentWorker iniciado...");
    }

    private void process() {
        while (true) {
            try {
                OrderMessage message = broker.consume();
                System.out.println("Procesando pago de: " + message.getCustomerName());

                boolean success = random.nextBoolean();

                if (success) {
                    message.setStatus(PaymentStatus.PAID);
                    System.out.println("Pago exitoso para orden: " + message.getId());
                } else {
                    message.setRetryCount(message.getRetryCount() + 1);
                    System.out.println("Fallo intento #" + message.getRetryCount() + " para " + message.getId());

                    if (message.getRetryCount() >= 3) {
                        message.setStatus(PaymentStatus.FAILED);
                        broker.sendToDeadLetter(message);
                        continue;
                    }

                    broker.publish(message);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}