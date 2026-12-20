package notification.data;

import java.util.*;
import java.util.ArrayList;

public enum ChannelType {
    SMS,
    EMAIL,
    PUSH;

    public static List<ChannelType> getAll() {
        return new ArrayList<>(Arrays.asList(ChannelType.values()));
    }
}
