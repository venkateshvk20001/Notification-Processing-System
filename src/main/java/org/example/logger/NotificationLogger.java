package org.example.logger;

import org.example.model.Notification;

public class NotificationLogger {

    public void getLogger(Notification notification){
        System.out.println("Notification Status: " + notification.getStatus());
    }

}
