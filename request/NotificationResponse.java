package in.personal.request;

import in.personal.enums.NotificationChannel;
import in.personal.enums.NotificationStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotificationResponse {

    private long id ;
    private NotificationStatus status ;
    private String message;
    private NotificationChannel channel;
    private LocalDateTime createdAt ;
    private String prividerResponseId ;
    private String errorCode ;
    private String errorMessage ;
}
