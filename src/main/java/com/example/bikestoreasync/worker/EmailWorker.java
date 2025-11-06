package com.example.bikestoreasync.worker;

import org.springframework.stereotype.Component;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Component
public class EmailWorker {

    public EmailWorker() {
        var executor = Executors.newSingleThreadScheduledExecutor();
        executor.scheduleAtFixedRate(this::sendEmails, 5, 5, TimeUnit.SECONDS);
    }

    private void sendEmails() {
        System.out.println("EmailWorker revisando pagos completados...");
    }
}