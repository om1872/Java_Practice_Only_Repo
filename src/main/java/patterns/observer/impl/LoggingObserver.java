package patterns.observer.impl;

import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import patterns.observer.IObservable;
import patterns.observer.IObserver;

public class LoggingObserver implements IObserver {
    Logger logger = Logger.getLogger(LoggingObserver.class.getName());
    @Override
    public void sendNotification(IObservable observable) {
        NotificationContext context = observable.getContext();
        logger.log(Level.INFO, "Notification has been sent");

        if(context != null) {
            Map<String, Object> properties = context.getProperties();
            if(properties.containsKey("items")) {
                List<String> items = (List<String>) properties.get("items");
                for(String item : items) {
                    logger.info("Item order placed : " + item);
                }
            }
        } else {
            logger.log(Level.INFO, "No context found");
        }
    }
}
