package notification.impl;

import java.util.List;
import notification.INotification;
import notification.data.ChannelType;
import notification.data.NotificationParameters;
import notification.data.NotificationType;

public class NotificationFactory {
    public INotification createNotification(String recipientID, NotificationParameters parameters, NotificationType type, List<ChannelType> supportedChannels) {
        return switch (type) {
            case OTP -> new OTPNotification(recipientID, parameters, supportedChannels);
            case ORDER_PLACED -> new OrderPlacedNotification(recipientID, parameters, supportedChannels);
        };
    }
}
