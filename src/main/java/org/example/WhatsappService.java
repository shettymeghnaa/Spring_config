package org.example;

import org.springframework.stereotype.Component;

@Component(value = "wa")
public class WhatsappService implements NotificationService{
    @Override
    public void sendMessage(String msg) {
        System.out.println("Message is sent via WhatsApp");
    }
}
