package in.personal.request;

import in.personal.enums.NotificationChannel;
import in.personal.enums.NotificationPriority;
import in.personal.enums.NotificationType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Builder
@Getter
@Setter
public class NotificationRequest {
    private long id;
    private String recipient ;
    private  String sender ;
    private String subject ;
    private String body ;
    private NotificationChannel channel ;
    private NotificationPriority priority;
    private NotificationType type ;
    private Map<String, Object> metadata ;
    private String templateName ;
    private Map<String, Object> templateVariables ;
    private List<String> attachment;
    private LocalDateTime createdAt ;
}
