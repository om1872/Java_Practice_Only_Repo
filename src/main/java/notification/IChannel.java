package notification;

import notification.data.NotificationParameters;

public interface IChannel {
    void sendNotification(INotification notification);
    String getTemplate(NotificationParameters params);
}
