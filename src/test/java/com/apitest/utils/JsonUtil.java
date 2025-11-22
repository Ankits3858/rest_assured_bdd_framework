package com.apitest.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonUtil {
    private static final Logger logger = LogManager.getLogger(JsonUtil.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static <T> T deserializeJson(String json, Class<T> clazz) {
        try {
            logger.debug("Deserializing JSON to " + clazz.getSimpleName());
            return objectMapper.readValue(json, clazz);
        } catch (IOException e) {
            logger.error("Failed to deserialize JSON", e);
            throw new RuntimeException("Failed to deserialize JSON", e);
        }
    }

    public static String serializeToJson(Object object) {
        try {
            logger.debug("Serializing object to JSON");
            return objectMapper.writeValueAsString(object);
        } catch (IOException e) {
            logger.error("Failed to serialize object to JSON", e);
            throw new RuntimeException("Failed to serialize object to JSON", e);
        }
    }

    public static String readJsonFromFile(String filePath) {
        try {
            logger.info("Reading JSON from file: " + filePath);
            return new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (IOException e) {
            logger.error("Failed to read JSON file: " + filePath, e);
            throw new RuntimeException("Failed to read JSON file: " + filePath, e);
        }
    }

    public static <T> T readJsonFileToObject(String filePath, Class<T> clazz) {
        try {
            logger.info("Reading JSON file to object: " + filePath);
            return objectMapper.readValue(new File(filePath), clazz);
        } catch (IOException e) {
            logger.error("Failed to read JSON file to object: " + filePath, e);
            throw new RuntimeException("Failed to read JSON file to object: " + filePath, e);
        }
    }

    public static void writeJsonToFile(Object object, String filePath) {
        try {
            logger.info("Writing JSON to file: " + filePath);
            objectMapper.writeValue(new File(filePath), object);
        } catch (IOException e) {
            logger.error("Failed to write JSON to file: " + filePath, e);
            throw new RuntimeException("Failed to write JSON to file: " + filePath, e);
        }
    }

    public static String prettyPrintJson(String json) {
        Object jsonObject = gson.fromJson(json, Object.class);
        return gson.toJson(jsonObject);
    }

    public static boolean isValidJson(String json) {
        try {
            objectMapper.readTree(json);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
