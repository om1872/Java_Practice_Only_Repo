package patterns.observer.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import patterns.observer.IObservable;
import patterns.observer.IObserver;

public class NotificationObservable implements IObservable {
    NotificationContext context;
    List<IObserver> observers = new ArrayList<>();
    Logger log =  Logger.getLogger(NotificationObservable.class.getName());

    public void addObserver(IObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        log.info("An event happened sending notification");
        sendNotification();
    }

    private void sendNotification() {
        for (IObserver observer : observers) {
            try {
                observer.sendNotification(this);
            } catch (Exception e) {
                log.warning(e.getMessage());
            }
        }
    }

    public NotificationContext getContext() {
        return context;
    }

    @Override
    public void setContext(NotificationContext context) {
        this.context = context;
    }
}
