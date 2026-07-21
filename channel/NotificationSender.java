package in.personal.channel;


import in.personal.enums.NotificationChannel;
import in.personal.request.NotificationRequest;
import in.personal.request.NotificationResponse;

public interface NotificationSender {

    boolean supports(NotificationChannel channel);

    NotificationResponse send(NotificationRequest request);
}