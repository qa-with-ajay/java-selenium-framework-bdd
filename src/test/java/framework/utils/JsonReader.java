package framework.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public final class JsonReader {
    private static final ObjectMapper mapper = new ObjectMapper();

    private JsonReader() {
    }

    private static final Logger logger = LogManager.getLogger(JsonReader.class);
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();


    public static JsonObject readJsonObject(String filePath) {
        try (Reader reader = Files.newBufferedReader(Paths.get(filePath), StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            logger.error("Failed to read JSON object: {}", filePath, e);
            return null;
        }
    }

    public static JsonArray readJsonArray(String filePath) {
        try (Reader reader = Files.newBufferedReader(Paths.get(filePath), StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonArray();
        } catch (Exception e) {
            logger.error("Failed to read JSON array: {}", filePath, e);
            return null;
        }
    }

    public static Map<String, Object> readJsonAsMap(String filePath) {
        try (Reader reader = Files.newBufferedReader(Paths.get(filePath))) {
            Type type = new TypeToken<Map<String, Object>>() {
            }.getType();
            return GSON.fromJson(reader, type);
        } catch (Exception e) {
            logger.error("Map conversion failed: {}", filePath, e);
            return Collections.emptyMap();
        }
    }

    public static Map<String, String> getJsonObjectToMap(JsonObject jsonObject) {
        if (jsonObject == null) return Collections.emptyMap();

        Map<String, String> map = new HashMap<>();
        jsonObject.entrySet().forEach(entry ->
                map.put(entry.getKey(), String.valueOf(entry.getValue()))
        );
        return map;
    }

    public static List<Map<String, String>> readJsonAsListOfMaps(String filePath) {
        try (Reader reader = Files.newBufferedReader(Paths.get(filePath))) {
            Type type = new TypeToken<List<Map<String, Object>>>() {
            }.getType();
            return GSON.fromJson(reader, type);
        } catch (Exception e) {
            logger.error("List<Map> conversion failed: {}", filePath, e);
            return Collections.emptyList();
        }
    }

    public static boolean writeMapToJsonFile(Map<String, Object> map, String path) {
        try (Writer writer = Files.newBufferedWriter(Paths.get(path), StandardCharsets.UTF_8)) {
            GSON.toJson(map, writer);
            return true;
        } catch (IOException e) {
            logger.error("Failed to write JSON file: {}", path, e);
            return false;
        }
    }

    public static Map<String, Object> loadFromResources(Class<?> clazz, String filePath) {
        try (InputStream is = clazz.getClassLoader().getResourceAsStream(filePath)) {
            if (is == null) return Collections.emptyMap();

            Type type = new TypeToken<Map<String, Object>>() {
            }.getType();
            return GSON.fromJson(new InputStreamReader(is), type);
        } catch (Exception e) {
            logger.error("Resource load failed: {}", filePath, e);
            return Collections.emptyMap();
        }
    }

    public static Map<String, Map<String, Object>> readData(String filePath) {
        try {
            return mapper.readValue(new File(filePath), new TypeReference<>() {
            });
        } catch (Exception e) {
            throw new RuntimeException("Unable to read json: " + filePath, e);
        }
    }
}