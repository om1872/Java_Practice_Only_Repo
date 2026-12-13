package tomato;

import java.time.LocalDateTime;
import java.util.List;
import tomato.entities.Item;

public interface IOrder {
    String getId();

    Double getTotalPrice();

    void setStatus(String status);

    String getStatus();

    void setItems(List<Item> items);

    void setDeliveryAddress(String deliveryAddress);

    void setScheduledTime(LocalDateTime scheduledTime);
}
