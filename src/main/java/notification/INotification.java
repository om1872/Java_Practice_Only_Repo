package notification;

import java.util.List;
import notification.data.ChannelType;
import notification.data.NotificationParameters;
import notification.data.NotificationType;

public interface INotification {
    NotificationType getType();
    String getRecipientId();
    List<ChannelType> getSupportedChannels();
    boolean isChannelSupported(ChannelType channel);
    NotificationParameters getNotificationParameters();
}
