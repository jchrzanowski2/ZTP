package com.example.lab2.controller;

import com.example.lab2.model.Notification;
import com.example.lab2.model.NotificationStatus;
import com.example.lab2.repository.NotificationRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@RestController
@RequestMapping("/api/notifications")
@Profile("api")
public class NotificationController {

    private final NotificationRepository repository;

    public NotificationController(NotificationRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Notification> create(@RequestBody Notification notification) {

        ZoneId userZone = ZoneId.of(notification.getTimezone());
        ZonedDateTime userDateTime = ZonedDateTime.of(notification.getScheduledTime(), userZone);

        LocalDateTime serverTime = userDateTime.withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime();

        notification.setScheduledTime(serverTime);

        return ResponseEntity.ok(repository.save(notification));
    }

    @PatchMapping("/{id}/cancel")
    @Transactional
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        Notification n = repository.findById(id).orElseThrow();
        if (n.getStatus() == NotificationStatus.SENT) {
            return ResponseEntity.badRequest().build();
        }
        n.setStatus(NotificationStatus.CANCELED);
        repository.save(n);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/send-now")
    @Transactional
    public ResponseEntity<Void> sendNow(@PathVariable Long id) {
        Notification n = repository.findById(id).orElseThrow();
        if (n.getStatus() != NotificationStatus.PENDING) {
            return ResponseEntity.badRequest().build();
        }

        n.setScheduledTime(LocalDateTime.now().minusSeconds(1));
        repository.save(n);
        return ResponseEntity.noContent().build();
    }
}