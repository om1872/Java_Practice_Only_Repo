package notification.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import notification.INotification;
import notification.INotificationObservable;
import notification.INotificationObserver;

public class NotificationObservable implements INotificationObservable {
    List<INotificationObserver> observers;

    @Override
    public List<INotificationObserver> getObservers() {
        return this.observers;
    }

    @Override
    public void setObservers(INotificationObserver... observer) {
        this.observers = new ArrayList<>(Arrays.asList(observer));
    }

    @Override
    public void addObserver(INotificationObserver observer) {
        this.observers.add(observer);
    }

    @Override
    public void removeObserver(INotificationObserver observer) {
        this.observers.remove(observer);
    }

    @Override
    public void notify(INotification notification) {
        for (INotificationObserver observer : this.observers) {
            try {
                observer.update(this, notification);
            } catch (Exception e) {
                System.out.println("Observer " + observer.getClass().getSimpleName() + " failed: " + e.getMessage());
            }
        }
    }
}
