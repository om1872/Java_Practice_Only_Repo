package notification;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import notification.data.NotificationType;

public class OrderServiceClient {
    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();

        String userId = UUID.randomUUID().toString();
        NotificationType orderPlaced = NotificationType.ORDER_PLACED;
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("userId", userId);
        parameters.put("orderPlaced", orderPlaced);
        parameters.put("orderId", UUID.randomUUID().toString());
        parameters.put("total", 100);

        notificationService.notify(userId, orderPlaced, parameters);

        String otpUserId = UUID.randomUUID().toString();
        Map<String, Object> otpParams = new HashMap<>();
        otpParams.put("otpCode", "847291");
        otpParams.put("expiryMinutes", 5);
        notificationService.notify(otpUserId, NotificationType.OTP, otpParams);
    }
}
