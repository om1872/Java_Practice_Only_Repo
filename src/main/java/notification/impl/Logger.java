package notification.impl;

import notification.INotification;
import notification.INotificationObservable;
import notification.INotificationObserver;

public class Logger implements INotificationObserver {
    @Override
    public void update(INotificationObservable observable, INotification notification) {
        System.out.println("\n");
        System.out.println("Logger - " + observable.getClass().getSimpleName() + " - " + notification.getClass().getSimpleName());
        System.out.println("Notification " + notification.getType() + " triggered for recipientId = " + notification.getRecipientId());
        System.out.println("\n");
    }
}
