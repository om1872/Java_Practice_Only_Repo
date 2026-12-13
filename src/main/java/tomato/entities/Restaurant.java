package tomato.entities;

import java.util.List;

public class Restaurant {
    int id;
    String name;
    String location;
    List<Item> items;

    public Restaurant(int id, String name, String location, List<Item> items) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.items = items;
    }

    public List<Item> getRestaurantItems() {
        return items;
    }

    public String getLocation() {
        return location;
    }

    public String getName() {
        return name;
    }
}
