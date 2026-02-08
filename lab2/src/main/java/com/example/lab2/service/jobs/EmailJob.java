package com.example.lab2.service.jobs;

import com.example.lab2.model.ChannelType;
import com.example.lab2.model.Notification;
import com.example.lab2.model.NotificationStatus;
import com.example.lab2.repository.NotificationRepository;
import com.example.lab2.service.WorkerLogic;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Profile("email")
public class EmailJob {

    private final NotificationRepository repository;
    private final WorkerLogic workerLogic;

    public EmailJob(NotificationRepository repository, WorkerLogic workerLogic) {
        this.repository = repository;
        this.workerLogic = workerLogic;
    }

    @Scheduled(fixedDelay = 1000)
    public void run() {
        List<Notification> tasks = repository.findByChannelAndStatusAndScheduledTimeLessThanEqual(
                ChannelType.EMAIL,
                NotificationStatus.PENDING,
                LocalDateTime.now()
        );

        for (Notification task : tasks) {
            workerLogic.processSingleNotification(task.getId(), "EMAIL-WORKER");
        }
    }
}