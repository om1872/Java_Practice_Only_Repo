package patterns.adapter.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import patterns.adapter.IObjectDataAdapter;
import patterns.adapter.JsonFormatting;
import patterns.adapter.third_party.ObjectDataProvider;

public class ObjectDataProviderAdapter implements IObjectDataAdapter {
    private final ObjectDataProvider objectDataProvider;

    public ObjectDataProviderAdapter(ObjectDataProvider objectDataProvider) {
        this.objectDataProvider = objectDataProvider;
    }

    @Override
    public String getJSONData() {
        Object data = objectDataProvider.getObjectData();
        if (!(data instanceof Map<?, ?> dataMap)) {
            return "{}";
        }
        Map<String, Object> normalized = new LinkedHashMap<>();
        for (Map.Entry<?, ?> entry : dataMap.entrySet()) {
            normalized.put(entry.getKey().toString(), entry.getValue());
        }
        return JsonFormatting.objectFromMap(normalized);
    }
}