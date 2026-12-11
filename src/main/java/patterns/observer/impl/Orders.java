package patterns.observer.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import patterns.observer.IObservable;

public class Orders {
    private final List<String > items = new ArrayList<>(List.of("Burger", "Pizza", "Coffee"));

    private final IObservable observable;

    public Orders(IObservable observable) {
        NotificationContext context = new NotificationContext(new HashMap<>());
        context.setProperty("items", items);
        observable.setContext(context);
        this.observable = observable;
    }

    public void placeOrder() {
        System.out.println("Placing order...");
        System.out.println("Items :");
        for (var item : items) {
            System.out.println(item);
        }
        System.out.println("Order placed");
        observable.notifyObservers();
    }




}
