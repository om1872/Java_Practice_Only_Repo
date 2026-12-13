package tomato.factory.impl;

import java.time.LocalDateTime;
import java.util.List;
import tomato.IOrder;
import tomato.entities.Item;
import tomato.entities.User;
import tomato.factory.IOrderFactory;
import tomato.impl.DeliveryOrder;
import tomato.impl.PickupOrder;

public class ScheduledOrderFactory implements IOrderFactory {
    @Override
    public IOrder createOrder(User user, String orderType, LocalDateTime orderTime) {
        IOrder order = null;

        if (user == null) {
            throw new RuntimeException("No active user in Cart");
        }

        int userId = user.getId();
        List<Item> orderItems = user.getCartItems();


        switch (orderType) {
            case "DELIVERY" -> {
                order = new DeliveryOrder(userId);
                order.setDeliveryAddress(user.getDeliveryAddress());
                order.setScheduledTime(orderTime);
            }
            case "PICKUP" -> {
                order = new PickupOrder(userId);
                order.setScheduledTime(orderTime);
            }
            default -> throw new RuntimeException("Invalid Order");
        };


        order.setItems(orderItems);

        return order;
    }
}
