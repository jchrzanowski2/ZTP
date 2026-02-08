package com.example.lab2.service.worker;

import com.example.lab2.model.ChannelType;
import com.example.lab2.model.Notification;
import org.springframework.stereotype.Component;
import java.util.Random;

@Component
public class PushWorker implements ChannelWorker {
    private final Random random = new Random();

    @Override
    public boolean supports(ChannelType type) {
        return type == ChannelType.PUSH;
    }

    @Override
    public void send(Notification notification) throws Exception {
        System.out.println("[PUSH-WORKER] Processing: " + notification.getContent() + " to " + notification.getRecipient());

        if (random.nextInt(100) < 30) {
            throw new Exception("Push server error");
        }

        System.out.println("[PUSH-WORKER] Sent successfully!");
    }
}