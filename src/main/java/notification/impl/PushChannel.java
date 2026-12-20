package notification.impl;

import java.util.stream.Collectors;
import notification.IChannel;
import notification.INotification;
import notification.data.NotificationParameters;

public class PushChannel implements IChannel {
    @Override
    public void sendNotification(INotification notification) {
        System.out.println("Send push notification");
        System.out.println("Push sent to user with recipientId = " + notification.getRecipientId() );
        System.out.println(getTemplate(notification.getNotificationParameters()));
    }

    @Override
    public String getTemplate(NotificationParameters params) {
        String data = params.getParameters().entrySet()
                .stream()
                .map(entry -> entry.getKey() + "-" + entry.getValue())
                .collect(Collectors.joining("\n"));
        return """ 
                 ====== PUSH ======
                    %s
                 ====== PUSH ======
                 """.formatted(data);
    }
}
