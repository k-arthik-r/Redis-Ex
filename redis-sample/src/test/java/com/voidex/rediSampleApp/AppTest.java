package com.voidex.rediSampleApp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AppTest {

private static RedisService redisService;

    @BeforeAll
    static void setupAll() {
        redisService = new RedisService("localhost", 6379);
    }

    @AfterAll
    static void tearDownAll() {
        redisService.close();
    }

    @BeforeEach
    void clearBeforeEach() {
        redisService.remove("testKey");
    }

    @Test
    @DisplayName("Store and Retrieve a value from Redis")
    void testStoreAndRetrieve() {
        redisService.store("testKey", "testValue");
        String retrievedValue = redisService.retrieve("testKey");
        assertEquals("testValue", retrievedValue, "Value retrieved should match the stored value");
    }

    @Test
    @DisplayName("Retrieve non-existing key should return null")
    void testRetrieveNonExistingKey() {
        String result = redisService.retrieve("nonExistingKey");
        assertNull(result, "Retrieving a missing key should return null");
    }

    @Test
    @DisplayName("Remove a key from Redis")
    void testRemoveKey() {
        redisService.store("testKey", "testValue");
        assertNotNull(redisService.retrieve("testKey"), "Key should exist before removal");
        redisService.remove("testKey");
        assertNull(redisService.retrieve("testKey"), "Key should not exist after removal");
    }
}
