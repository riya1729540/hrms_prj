package org.example.task4;

public class SmsSender implements NotificationSender {
    @Override
    public void send(String message) {
        System.out.println("[SMS] " + message);
    }
}
