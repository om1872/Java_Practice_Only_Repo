package tomato.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import tomato.IOrder;
import tomato.entities.Item;

public class PickupOrder implements IOrder {
    String id;
    int userId;
    List<Item> items;
    Double totalPrice = 0D;
    String deliveryAddress;
    LocalDateTime scheduledTime;
    String status;

    public PickupOrder(int userId) {
        this.id = UUID.randomUUID().toString();
        this.userId = userId;
    }

    public String getId() {
        return id;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setItems(List<Item> items) {
        List<Item> itemList = new ArrayList<>();
        for (Item item : items) {
            Item item1 = item.getCopy();
            itemList.add(item1);
        }
        this.items = itemList;
        this.totalPrice = getTotalItemsPrice();
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    private Double getTotalItemsPrice() {
        Double totalPrice = 0D;
        for (Item item : items) {
            totalPrice += item.getPrice();
        }
        return totalPrice;
    }
}
