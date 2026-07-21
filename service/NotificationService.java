package in.personal.service;

import in.personal.request.NotificationRequest;
import in.personal.request.NotificationResponse;

public interface NotificationService {

    NotificationResponse send(NotificationRequest request);
}