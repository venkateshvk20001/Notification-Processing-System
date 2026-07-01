package org.example.notification;

import org.example.model.Notification;

public interface NotificationSender {

    void send(Notification notification);

}
