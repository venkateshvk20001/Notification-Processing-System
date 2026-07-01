package org.example.notification;

import org.example.enums.NotificationType;

public class NotificationChannelResolver {

    public NotificationSender getType(NotificationType type){
        switch (type){
            case EMAIL:
                return new EmailSender();
            case SMS:
                return new SmsSender();
            case FTR:
                return new FtrSender();
            case PUSH:
                return new PushSender();
            default:
               throw new RuntimeException("UNKNOWN Sender");
        }
    }

}
