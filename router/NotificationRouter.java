package in.personal.router;

import in.personal.channel.NotificationSender;
import in.personal.enums.NotificationChannel;
import in.personal.request.NotificationRequest;
import in.personal.request.NotificationResponse;
import in.personal.exception.ChannelNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NotificationRouter {

    private final List<NotificationSender> senders;

    public NotificationRouter(List<NotificationSender> senders) {
        this.senders = senders;
    }

    public NotificationResponse route(NotificationRequest request) {

        NotificationChannel channel = request.getChannel();

        NotificationSender sender = senders.stream()
                .filter(s -> s.supports(channel) )
                .findFirst()
                .orElseThrow(() ->
                        new ChannelNotFoundException(
                                "No sender found for channel : " + channel));

        return sender.send(request);
    }
}
