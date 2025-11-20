package com.fn.fortyNexus.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
public class JsonUtils {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private JsonUtils() {
    }

    public static String stringify(final Object obj) {
        if (null == obj) {
            return null;
        }

        try {
            return objectMapper.writeValueAsString(obj);
        } catch (final Exception exp) {
            log.error("##Exception## occurred while stringify");
            throw new IllegalArgumentException(exp);
        }
    }

    public static JsonNode parse(final String str) {
        try {
            return objectMapper.readTree(str);
        }
        catch (final Exception exp) {
            log.error("##Exception## occurred while stringify");
            throw new IllegalArgumentException(exp);
        }
    }

    public static <T> T value(final JsonNode node, Class<T> clazz) {
        try {
            return objectMapper.treeToValue(node, clazz);
        }
        catch (final Exception exp) {
            log.error("##Exception## occurred while converting tree to value");
            throw new IllegalArgumentException(exp);
        }
    }

    public static <T> T parse(final Object str, Class<T> clazz) {
        try {
            String jsonString = stringify(str);
            if (jsonString == null || jsonString.trim().isEmpty() || "null".equals(jsonString)) {
                return null;
            }
            return objectMapper.readValue(jsonString, clazz);
        }
        catch (final Exception exp) {
            log.error("##Exception## occurred while stringify");
            throw new IllegalArgumentException(exp);
        }
    }

    public static ObjectNode requestBody(final String query, Map<String, Object> variables) {
        ObjectNode requestBody = objectMapper.createObjectNode();
        requestBody.put("query", query);
        if(null != variables) {
            requestBody.set("variables", objectMapper.valueToTree(variables));
        }
        return requestBody;
    }
}
