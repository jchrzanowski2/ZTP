package com.example.lab2.repository;

import com.example.lab2.model.ChannelType;
import com.example.lab2.model.Notification;
import com.example.lab2.model.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByChannelAndStatusAndScheduledTimeLessThanEqual(
            ChannelType channel,
            NotificationStatus status,
            LocalDateTime now
    );
}