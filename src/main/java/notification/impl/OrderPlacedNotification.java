package notification.impl;

import java.util.List;
import notification.INotification;
import notification.data.ChannelType;
import notification.data.NotificationParameters;
import notification.data.NotificationType;

public class OrderPlacedNotification implements INotification {
    private final String recipientId;
    private final List<ChannelType> supportedChannels;
    private final NotificationParameters parameters;

    public OrderPlacedNotification(String recipientId, NotificationParameters parameters, List<ChannelType> supportedChannels) {
        this.recipientId = recipientId;
        this.parameters = parameters;
        this.supportedChannels = List.copyOf(supportedChannels);
    }

    @Override
    public NotificationType getType() {
        return NotificationType.ORDER_PLACED;
    }

    @Override
    public String getRecipientId() {
        return this.recipientId;
    }

    @Override
    public List<ChannelType> getSupportedChannels() {
        return this.supportedChannels;
    }

    @Override
    public boolean isChannelSupported(ChannelType channel) {
        return supportedChannels.contains(channel);
    }

    @Override
    public NotificationParameters getNotificationParameters() {
        return this.parameters;
    }

    @Override
    public String toString() {
        return "OrderPlacedNotification{recipientId=" + recipientId + ", channels=" + supportedChannels + "}";
    }
}
