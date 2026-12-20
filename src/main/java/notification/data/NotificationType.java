package notification.data;

import java.util.ArrayList;
import java.util.List;

public enum NotificationType {
    ORDER_PLACED,
    OTP;

    public static List<ChannelType> getSupportedChannel(NotificationType type) {
        return switch (type) {
            case ORDER_PLACED -> new ArrayList<>(ChannelType.getAll());
            case OTP -> new ArrayList<>(List.of(ChannelType.SMS, ChannelType.EMAIL));
        };
    }
}
