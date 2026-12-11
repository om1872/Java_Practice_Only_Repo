package patterns.observer;

import patterns.observer.impl.NotificationObservable;
import patterns.observer.impl.LoggingObserver;
import patterns.observer.impl.Orders;

public class ObserverPattern {
    public static void main(String[] args) {
        IObserver observer1 = new LoggingObserver();
        IObserver observer2 = new LoggingObserver();

        IObservable observable = new NotificationObservable();

        observable.addObserver(observer1);
        observable.addObserver(observer2);

        Orders order1 = new Orders(observable);
        order1.placeOrder();


    }
}
