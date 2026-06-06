package framework.context;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class DriverContext {

    private DriverContext() {
    }

    private static final ThreadLocal<Map<String, String>> CONTEXT = ThreadLocal.withInitial(ConcurrentHashMap::new);

    public static void set(String key, String value) {
        CONTEXT.get().put(key, value);
    }

    public static String get(String key) {
        return CONTEXT.get().get(key);
    }

    public static void setAll(Map<String, String> data) {
        CONTEXT.get().putAll(data);
    }

    public static Map<String, String> getAll() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }
}