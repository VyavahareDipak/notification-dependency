package in.personal.service;



import in.personal.processor.NotificationProcessor;
import in.personal.request.NotificationRequest;
import in.personal.request.NotificationResponse;
import in.personal.router.NotificationRouter;
import in.personal.validator.NotificationValidator;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultNotificationService implements NotificationService {

    private final List<NotificationProcessor> processors;
    private final List<NotificationValidator> validators;
    private final NotificationRouter router;

    public DefaultNotificationService(List<NotificationProcessor> processors,
                                      List<NotificationValidator> validators,
                                      NotificationRouter router) {

        this.processors = processors;
        this.validators = validators;
        this.router = router;
    }

    @Override
    public NotificationResponse send(NotificationRequest request) {

        // Step 1 : Validate
        validators.stream()
                .filter(v -> v.supports(request.getChannel()))
                .forEach(v -> v.validate(request));

        // Step 2 : Process
        processors.forEach(p -> p.process(request));

        // Step 3 : Route
        return router.route(request);
    }
}