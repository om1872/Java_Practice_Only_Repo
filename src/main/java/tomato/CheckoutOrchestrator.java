package tomato;
import java.time.LocalDateTime;
import java.util.*;
import tomato.entities.Restaurant;
import tomato.entities.User;
import tomato.payment.PaymentService;

public class CheckoutOrchestrator {
    private final IRestaurantService restaurantService;
    private final OrderManager orderManager;
    private final PaymentService paymentService;

    public CheckoutOrchestrator(IRestaurantService restaurantService) {
        this.restaurantService = restaurantService;
        this.orderManager = new OrderManager();
        this.paymentService = new PaymentService();
    }

    public List<Restaurant> searchRestaurantsByLocation(String location) {
        return restaurantService.getRestaurantsByLocation(location);
    }

    public void placeOrder(User user, String orderType, LocalDateTime scheduledTime, String paymentMethod) {
        try {
            IOrder order = orderManager.placeOrder(user, orderType, scheduledTime);
            try {
                paymentService.pay(order.getId(), order.getTotalPrice(), paymentMethod);
                order.setStatus("SUCCEDED");
                notifyOrderStatus(order, user, order.getStatus());
                user.clearCart();
            } catch (Exception e) {
                order.setStatus("FAILED");
                notifyOrderStatus(order, user, order.getStatus());
            }
        } catch (Exception e) {
            System.out.println("Order Can't be placed");
            System.out.println(e.getMessage());
        }
    }

    private void notifyOrderStatus(IOrder order, User user, String status) {
        System.out.println("Order with orderId=" + order.getId() + " placed " + status + " for user=" + user.getUsername());
    }
}
