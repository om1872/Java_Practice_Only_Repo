package notification;

public interface INotificationObserver {
    void update(INotificationObservable observable, INotification notification);
}
