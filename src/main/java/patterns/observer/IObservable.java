package patterns.observer;

import patterns.observer.impl.NotificationContext;

public interface IObservable {
    void addObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers();
    NotificationContext getContext();
    void setContext(NotificationContext context);
}
