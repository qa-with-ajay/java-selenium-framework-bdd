package framework.context;

import java.util.Collections;
import java.util.Map;

public class DataContext {

    @SuppressWarnings("unchecked")
    public static Map<String, Object> current() {
        Map<String, Object> dataset = TestContext.getInstance()
                .get(
                        "dataset",
                        Map.class
                );
        
        if (dataset == null) {
            return Collections.emptyMap();
        }
        return dataset;
    }

    public static String getString(
            String key
    ) {
        Map<String, Object> data = current();
        if (data == null || data.isEmpty()) {
            return null;
        }

        Object value = data.get(key);

        return value == null
                ? null
                : value.toString();
    }

    public static Integer getInteger(
            String key
    ) {
        Map<String, Object> data = current();
        if (data == null || data.isEmpty()) {
            return null;
        }

        Object value = data.get(key);

        return value == null
                ? null
                : Integer.parseInt(
                value.toString()
        );
    }

    public static Boolean getBoolean(
            String key
    ) {
        Map<String, Object> data = current();
        if (data == null || data.isEmpty()) {
            return null;
        }

        Object value = data.get(key);

        return value == null
                ? null
                : Boolean.parseBoolean(
                value.toString()
        );
    }
}