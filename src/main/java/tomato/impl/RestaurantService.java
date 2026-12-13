package tomato.impl;

import java.util.List;
import tomato.IRestaurantService;
import tomato.entities.Restaurant;

public class RestaurantService implements IRestaurantService {
    List<Restaurant> restaurants;

    public RestaurantService(List<Restaurant> restaurants) {
        this.restaurants = restaurants;
    }

    @Override
    public List<Restaurant> getRestaurantsByLocation(String location) {
        return restaurants.stream()
                .filter(restaurant -> location.equals(restaurant.getLocation()))
                .toList();
    }
}
