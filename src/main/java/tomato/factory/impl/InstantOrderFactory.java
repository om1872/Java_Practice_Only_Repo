package tomato.factory.impl;

import java.util.*;
import java.time.LocalDateTime;
import tomato.IOrder;
import tomato.entities.Item;
import tomato.entities.User;
import tomato.factory.IOrderFactory;
import tomato.impl.DeliveryOrder;
import tomato.impl.PickupOrder;

public class InstantOrderFactory implements IOrderFactory {
    @Override
    public IOrder createOrder(User user, String orderType, LocalDateTime orderTime) {
        IOrder order = null;

        if (user == null) {
            throw new RuntimeException("No active user in Cart");
        }

        int userId = user.getId();
        List<Item> orderItems = user.getCartItems();


        if (orderItems == null) {
           throw new RuntimeException("No Items in Cart");
        }

        switch (orderType) {
            case "DELIVERY" -> {
                order = new DeliveryOrder(userId);
                order.setDeliveryAddress(user.getDeliveryAddress());
            }
            case "PICKUP" -> order = new PickupOrder(userId);
            default -> throw new RuntimeException("Invalid Order");
        };

        order.setItems(orderItems);

        return order;
    }
}
