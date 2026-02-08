package com.example.lab2.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Data
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    @Enumerated(EnumType.STRING)
    private ChannelType channel;

    private String recipient;
    private String timezone;

    private LocalDateTime scheduledTime;

    @Enumerated(EnumType.STRING)
    private NotificationStatus status;

    private int attemptCount;

    @PrePersist
    public void prePersist() {
        if (status == null) status = NotificationStatus.PENDING;
    }
}