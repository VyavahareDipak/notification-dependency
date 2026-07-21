package in.personal.validator;


import in.personal.enums.NotificationChannel;
import in.personal.request.NotificationRequest;

public interface NotificationValidator {

    boolean supports(NotificationChannel channel);

    void validate(NotificationRequest request);
}
