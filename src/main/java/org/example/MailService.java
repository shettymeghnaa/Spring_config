package org.example;

import org.springframework.stereotype.Component;

@Component(value = "mail")
public class MailService implements NotificationService{
    @Override
    public void sendMessage(String msg) {
        System.out.println("Message send via Mail");
    }
}
