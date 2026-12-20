package notification.impl;

import notification.IChannel;
import notification.INotification;
import notification.INotificationObservable;
import notification.INotificationObserver;
import notification.data.ChannelType;

public class NotificationChannelEngine implements INotificationObserver {

    @Override
    public void update(INotificationObservable observable, INotification notification) {
        for (ChannelType channelType : notification.getSupportedChannels()) {
            IChannel channel = switch (channelType) {
                case SMS -> new SMSChannel();
                case EMAIL -> new EmailChannel();
                case PUSH -> new PushChannel();
            };

            try {
                channel.sendNotification(notification);
            } catch (Exception e) {
                System.out.println("Channel " + channelType + " failed: " + e.getMessage());
            }
        }
    }
}
