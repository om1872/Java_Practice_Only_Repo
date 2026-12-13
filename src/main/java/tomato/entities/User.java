package tomato.entities;


import java.util.*;

public class User {
    private int id;
    private String firstName;
    private String lastName;
    private String location;
    private String deliveryAddress;

    Restaurant selectedRestaurant = null;
    List<Item> selectedItems = new ArrayList<>();

    public User(int id, String firstName, String lastName, String location) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.location = location;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setSelectedRestaurant(Restaurant selectedRestaurant) {
        this.selectedRestaurant = selectedRestaurant;
    }

    public void addItems(List<Item> items) {
        if (selectedRestaurant == null) {
            throw new RuntimeException("No restaurant selected");
        }
        this.selectedItems = items;
    }

    public void addItem(Item item) {
        if (selectedRestaurant == null) {
            throw new RuntimeException("No restaurant selected");
        }

        this.selectedItems.add(item);
    }

    public void removeItem(Item item) {
        if (selectedRestaurant == null) {
            throw new RuntimeException("No restaurant selected");
        }
        this.selectedItems.remove(item);
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getUsername() {
        return firstName + " " + lastName;
    }

    public List<Item> getCartItems() {
        return selectedItems;
    }

    public String getLocation() {
        return location;
    }

    public Restaurant getSelectedRestaurant() {
        return selectedRestaurant;
    }

    public void clearCart() {
        clearSelectedRestaurant();;
        clearItems();
    }

    private void clearSelectedRestaurant() {
        this.selectedRestaurant = null;
    }

    private void clearItems() {
        this.selectedItems.clear();
    }
}
