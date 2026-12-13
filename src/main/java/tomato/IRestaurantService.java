package tomato;

import java.util.List;
import tomato.entities.Restaurant;

public interface IRestaurantService {
    List<Restaurant> getRestaurantsByLocation(String location);
}
