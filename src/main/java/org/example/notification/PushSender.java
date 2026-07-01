package org.example.notification;

import org.example.enums.NotificationStatus;
import org.example.model.Notification;

public class PushSender implements NotificationSender{
    @Override
    public void send(Notification notification) {
        notification.setStatus(NotificationStatus.IN_PROGRESS);
        System.out.println("Pushing Notification to: " + notification.getRecipient());
    }
}
