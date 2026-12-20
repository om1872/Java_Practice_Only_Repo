package notification.impl;

import java.util.stream.Collectors;
import notification.IChannel;
import notification.INotification;
import notification.data.NotificationParameters;

public class EmailChannel implements IChannel {
    @Override
    public void sendNotification(INotification notification) {
        System.out.println("Send email notification");
        System.out.println("Email sent to user with recipientId = " + notification.getRecipientId() );
        System.out.println(getTemplate(notification.getNotificationParameters()));
        System.out.println();
    }

    @Override
    public String getTemplate(NotificationParameters params) {
        String data = params.getParameters().entrySet()
                .stream()
                .map(entry -> entry.getKey() + "-" + entry.getValue())
                .collect(Collectors.joining("\n"));
        return """ 
                 ====== EMAIL ======
                    %s
                 ====== EMAIL ======
                 """.formatted(data);
    }
}
