package tomato;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tomato.entities.Item;
import tomato.entities.Restaurant;
import tomato.entities.User;
import tomato.impl.RestaurantService;

public class TomatoApp {
    public static void main(String[] args) {
        int userIds = 0, restaurantIds = 0;
        User user1 = new User(++userIds, "John", "Doe", "pune");
        User user2 = new User(++userIds, "Jane", "Doe", "mumbai");

        Item panner = new Item("i1", "paneer", 100D);
        Item naan = new Item("i2", "naan", 200D);
        Item pavbhaji = new Item("i3", "pavbhaji", 300D);
        Item lassi =  new Item("i4", "lassi", 400D);
        Item misal = new Item("i5", "misal", 500D);
        Item tak = new Item("i6", "tak", 500D);

        List<Item> items1 = new ArrayList<>(List.of(panner, naan, lassi));
        List<Item> items2 = new ArrayList<>(List.of(pavbhaji, misal, tak));

        Restaurant restaurant1 = new Restaurant(++restaurantIds, "New Punjab", "pune", items1);
        Restaurant restaurant2 = new Restaurant(++restaurantIds, "New Punjab", "mumbai", items1);
        Restaurant restaurant3 = new Restaurant(++restaurantIds, "MH 12 Special", "pune", items2);
        Restaurant restaurant4 = new Restaurant(++restaurantIds, "MH 05 Special", "mumbai", items2);

        IRestaurantService restaurantService = new RestaurantService(List.of(restaurant1, restaurant2, restaurant3, restaurant4));

        CheckoutOrchestrator orchestrator = new CheckoutOrchestrator(restaurantService);

        // User 1 Journey
        System.out.println("User 1 Browses");
        List<Restaurant> restaurants = orchestrator.searchRestaurantsByLocation(user1.getLocation());
        for (Restaurant restaurant : restaurants) {
            System.out.println(restaurant.getName());
            if("New Punjab".equals(restaurant.getName())) {
                System.out.println("User selects New Punjab");
                user1.setSelectedRestaurant(restaurant);
            }
        }

        Restaurant user1SelectedRestaurant = user1.getSelectedRestaurant();

        for(Item item : user1SelectedRestaurant.getRestaurantItems()) {
            System.out.println(item.getName());
            if(Objects.equals(item.getCode(), "i1") || Objects.equals(item.getCode(), "i2")) {
                user1.addItem(item); // User 1 selects panner and naan
            }
        }

        orchestrator.placeOrder(user1, "PICKUP", null, "UPI");

        // User 2 Journey
        System.out.println("User 2 Browses");
        List<Restaurant> restaurants2 = orchestrator.searchRestaurantsByLocation(user2.getLocation());
        for (Restaurant restaurant : restaurants2) {
            System.out.println(restaurant.getName());
            if("MH 05 Special".equals(restaurant.getName())) {
                System.out.println("User selects MH 05 Special");
                user2.setSelectedRestaurant(restaurant);
            }
        }

        Restaurant user2SelectedRestaurant = user2.getSelectedRestaurant();

        for(Item item : user2SelectedRestaurant.getRestaurantItems()) {
            System.out.println(item.getName());
            if(Objects.equals(item.getCode(), "i3") || Objects.equals(item.getCode(), "i6")) {
                user2.addItem(item); // User 2 selects misal and tak
            }
        }

        LocalDateTime user2SchduledTime = LocalDateTime.now();
        user2SchduledTime = user2SchduledTime.plusDays(1);
        orchestrator.placeOrder(user2, "DELIVERY", user2SchduledTime, "CARD");
    }
}
