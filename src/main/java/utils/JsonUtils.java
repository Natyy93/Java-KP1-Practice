
package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.io.IOException;

public class JsonUtils {

    private static final ObjectMapper mapper = new ObjectMapper();

    private JsonUtils() {
    }

    public static JsonNode readJson(String filePath) {

        try (InputStream input = JsonUtils.class
                .getClassLoader()
                .getResourceAsStream(filePath)) {

            if (input == null) {
                throw new RuntimeException(
                        "JSON file not found: " + filePath
                );
            }

            return mapper.readTree(input);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to read JSON file: " + filePath, e
            );
        }
    }

    public static String getValue(JsonNode jsonNode, String key) {

        JsonNode value = jsonNode.get(key);

        if (value == null || value.isNull()) {
            throw new IllegalArgumentException(
                    "Missing JSON property: " + key
            );
        }

        return value.asText();
    }
}
