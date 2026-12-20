package notification;

import java.util.*;

public interface INotificationObservable {

    List<INotificationObserver> getObservers();
    void setObservers(INotificationObserver ...observer);
    void addObserver(INotificationObserver observer);
    void removeObserver(INotificationObserver observer);
    void notify(INotification notification);
}
