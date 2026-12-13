package tomato;

import java.time.LocalDateTime;
import java.util.*;
import tomato.entities.User;
import tomato.factory.IOrderFactory;
import tomato.factory.impl.InstantOrderFactory;
import tomato.factory.impl.ScheduledOrderFactory;

public class OrderManager {
    List<IOrder> orders = new ArrayList<>();
    IOrderFactory factory;


    public IOrder placeOrder(User user, String orderType, LocalDateTime scheduledTime) {
        if (scheduledTime == null || scheduledTime.isBefore(LocalDateTime.now())) {
            factory = new InstantOrderFactory();
        } else {
            factory = new ScheduledOrderFactory();
            System.out.println("Scheduling Order at " + scheduledTime);
        }

        IOrder order = factory.createOrder(user, orderType, scheduledTime);

        orders.add(order);
        return order;
    }
}
