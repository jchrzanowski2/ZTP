package com.example.lab2.service.worker;

import com.example.lab2.model.ChannelType;
import com.example.lab2.model.Notification;
import org.springframework.stereotype.Component;
import java.util.Random;

@Component
public class EmailWorker implements ChannelWorker {
    private final Random random = new Random();

    @Override
    public boolean supports(ChannelType type) {
        return type == ChannelType.EMAIL;
    }

    @Override
    public void send(Notification notification) throws Exception {
        System.out.println("[EMAIL-WORKER] Processing: " + notification.getContent() + " to " + notification.getRecipient());

        if (random.nextInt(100) < 30) {
            throw new Exception("Network error");
        }

        System.out.println("[EMAIL-WORKER] Sent successfully!");
    }
}