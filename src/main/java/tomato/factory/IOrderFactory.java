package tomato.factory;

import java.time.LocalDateTime;
import tomato.IOrder;
import tomato.entities.User;

public interface IOrderFactory {
    IOrder createOrder(User user, String orderType, LocalDateTime orderTime);
}
