package org.example.service;

import org.example.enums.NotificationStatus;
import org.example.logger.NotificationLogger;
import org.example.model.Notification;
import org.example.notification.NotificationChannelResolver;
import org.example.notification.NotificationSender;
import org.example.validator.NotificationValidator;

public class NotificationService {

    NotificationValidator validator = new NotificationValidator();

    NotificationChannelResolver resolver = new NotificationChannelResolver();

    NotificationLogger logger = new NotificationLogger();

    public void executeSend(Notification notification) {

        validator.validate(notification);

        logger.getLogger(notification);

        NotificationSender sender = resolver.getType(notification.getType());

        sender.send(notification);

        notification.setStatus(NotificationStatus.SENT);

        logger.getLogger(notification);

    }


}
