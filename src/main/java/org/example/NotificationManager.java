package org.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class NotificationManager {
    NotificationService ns;

    public NotificationManager(@Qualifier("mes") NotificationService ns) {
        this.ns = ns;
    }
    public void Alert(String message){
        System.out.println("Alert: "+message);
        ns.sendMessage(message);
    }
    public void Success(String message){
        System.out.println("Success: "+message);
        ns.sendMessage(message);
    }
}
