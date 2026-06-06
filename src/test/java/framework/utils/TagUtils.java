package framework.utils;

import io.cucumber.testng.PickleWrapper;

public final class TagUtils {

    private TagUtils() {
    }

    public static String getTagValue(PickleWrapper pickle, String tagKey) {
        return pickle.getPickle()
                .getTags()
                .stream()
                .filter(tag -> tag.startsWith(tagKey + "="))
                .findFirst()
                .map(tag -> tag.replace(tagKey + "=", ""))
                .orElse(null);
    }
}