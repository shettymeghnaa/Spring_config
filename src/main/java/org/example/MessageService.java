package org.example;

import org.springframework.stereotype.Component;

@Component(value = "mes")
public class MessageService implements NotificationService{
    @Override
    public void sendMessage(String msg) {
        System.out.println("Message send via Phone Messages");
    }
}
