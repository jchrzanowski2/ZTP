package com.example.lab2.service;

import com.example.lab2.model.Notification;
import com.example.lab2.model.NotificationStatus;
import com.example.lab2.repository.NotificationRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Component
public class WorkerLogic {

    private final NotificationRepository repository;
    private final Random random = new Random();

    public WorkerLogic(NotificationRepository repository) {
        this.repository = repository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processSingleNotification(Long notificationId, String workerName) {
        Notification notification = repository.findById(notificationId).orElse(null);

        if (notification == null || notification.getStatus() != NotificationStatus.PENDING) {
            return;
        }

        try {
            System.out.println("[" + workerName + "] Processing: " + notification.getContent() + " to " + notification.getRecipient());

            if (random.nextInt(100) < 30) {
                throw new Exception("Network error");
            }

            notification.setStatus(NotificationStatus.SENT);
            System.out.println("[" + workerName + "] Sent successfully!");

        } catch (Exception e) {
            handleFailure(notification, e.getMessage(), workerName);
        }

        repository.save(notification);
    }

    private void handleFailure(Notification notification, String errorMsg, String workerName) {
        int newCount = notification.getAttemptCount() + 1;
        notification.setAttemptCount(newCount);

        if (newCount >= 3) {
            System.err.println("[" + workerName + "] Attempt limit reached. Marking FAILED.");
            notification.setStatus(NotificationStatus.FAILED);
        } else {
            System.out.println("[" + workerName + "] Error: " + errorMsg + ". Retrying (" + newCount + "/3)...");
        }
    }
}