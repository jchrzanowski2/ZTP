package com.example.lab2.service.worker;

import com.example.lab2.model.ChannelType;
import com.example.lab2.model.Notification;

public interface ChannelWorker {
    boolean supports(ChannelType type);
    void send(Notification notification) throws Exception;
}