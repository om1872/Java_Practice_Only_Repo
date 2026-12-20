package notification;

import java.util.Map;
import notification.data.NotificationParameters;
import notification.data.NotificationType;
import notification.impl.Logger;
import notification.impl.NotificationChannelEngine;
import notification.impl.NotificationFactory;
import notification.impl.NotificationObservable;

public class NotificationService {
    private final NotificationFactory notificationFactory;
    private final INotificationObservable observable;

    public NotificationService() {
        notificationFactory = new NotificationFactory();
        observable = new NotificationObservable();

        INotificationObserver logger = new Logger();
        INotificationObserver notificationObserver = new NotificationChannelEngine();

        observable.setObservers(logger, notificationObserver);
    }

    public NotificationService(NotificationFactory notificationFactory, INotificationObservable observable) {
        this.notificationFactory = notificationFactory;
        this.observable = observable;
    }

    public void notify(String recipientID, NotificationType type, Map<String, Object> parameters) {
        NotificationParameters notificationParameters = new NotificationParameters(parameters);

        INotification nf = notificationFactory.createNotification(recipientID, notificationParameters, type, NotificationType.getSupportedChannel(type));
        System.out.println("Notification created: " + nf);
        System.out.println("\n");

        observable.notify(nf);
    }
}
