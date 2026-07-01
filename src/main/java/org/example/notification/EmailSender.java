package org.example.notification;

import org.example.enums.NotificationStatus;
import org.example.model.Notification;

public class EmailSender implements NotificationSender{
    @Override
    public void send(Notification notification) {
        notification.setStatus(NotificationStatus.IN_PROGRESS);
        System.out.println("Sending EMAIL to : " + notification.getRecipient());
    }
}
