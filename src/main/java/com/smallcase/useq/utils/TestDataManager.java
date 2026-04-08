package com.smallcase.useq.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class TestDataManager {

    private static final ObjectMapper mapper = new ObjectMapper();
    private static final String TEST_DATA_PATH = "src/test/resources/testdata/";

    public static <T> T loadTestData(String filePath, Class<T> clazz) {
        try {
            return mapper.readValue(new File(TEST_DATA_PATH + filePath), clazz);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load test data: " + filePath, e);
        }
    }

    public static Map<String, Object> loadTestDataAsMap(String filePath) {
        try {
            return mapper.readValue(
                    new File(TEST_DATA_PATH + filePath),
                    new TypeReference<>() {});
        } catch (IOException e) {
            throw new RuntimeException("Failed to load test data: " + filePath, e);
        }
    }
}
