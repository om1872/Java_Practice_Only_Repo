package patterns.adapter.third_party.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import patterns.adapter.third_party.ObjectDataProvider;

public class SimpleObjectDataProviderImpl implements ObjectDataProvider {
    @Override
    public Object getObjectData() {
        Map<String, String> data = new LinkedHashMap<>();
        data.put("name", "John");
        data.put("surname", "Doe");
        data.put("age", "23");
        return data;
    }
}
