package in.personal.processor;

import in.personal.request.NotificationRequest;

public interface NotificationProcessor {

    void process(NotificationRequest request);
}
