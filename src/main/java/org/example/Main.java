package org.example;

import org.example.enums.NotificationStatus;
import org.example.enums.NotificationType;
import org.example.model.Notification;
import org.example.notification.NotificationSender;
import org.example.service.NotificationService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        NotificationService service = new NotificationService();

        Notification n1 = new Notification(1000L, "vak@gmail.com", "Email Sending",
                "Sending Message", NotificationType.EMAIL, NotificationStatus.UNKNOWN);
        Notification n2 = new Notification(2000L, "1442", "FTR Sending",
                "Sending Message", NotificationType.FTR, NotificationStatus.UNKNOWN);
        Notification n3 = new Notification(3000L, "9999999999", "SMS Sending",
                "Sending Message", NotificationType.SMS, NotificationStatus.UNKNOWN);

        Thread.sleep(2000);
        service.executeSend(n1);
        Thread.sleep(2000);
        service.executeSend(n2);
        Thread.sleep(2000);
        service.executeSend(n3);

    }
}