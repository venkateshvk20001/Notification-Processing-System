package org.example.validator;

import org.example.enums.NotificationStatus;
import org.example.model.Notification;

public class NotificationValidator {

    public void validate(Notification notification){
        if(notification.getStatus().equals(NotificationStatus.UNKNOWN)){

            if(notification == null){
                throw new IllegalArgumentException("Notification is NULL");
            }

            if(notification.getRecipient() == null){
                throw new IllegalArgumentException("Recipient is NULL");
            }

            if(notification.getMessage()==null){
                throw  new IllegalArgumentException("Notification Message is NULL");
            }

        } else {
            System.out.println("Notification is getting processed, status: " + notification.getStatus());
        }
    }
}
