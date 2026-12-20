package notification.data;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class NotificationParameters {
    private final Map<String, Object> parameters;

    public NotificationParameters(Map<String, Object> parameters) {
        this.parameters = parameters == null ? new HashMap<>() : new HashMap<>(parameters);
    }

    public Map<String, Object> getParameters() {
        return Collections.unmodifiableMap(parameters);
    }

    public Object getParameter(String key) {
        return parameters.get(key);
    }
}
