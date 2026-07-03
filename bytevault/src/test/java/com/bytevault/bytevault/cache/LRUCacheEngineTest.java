package com.bytevault.bytevault.cache;

import com.bytevault.bytevault.config.CacheProperties;
import com.bytevault.bytevault.exception.KeyNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LRUCacheEngineTest {

    private LRUCacheEngine cache;

    @BeforeEach
    void setUp() {

        CacheProperties properties = new CacheProperties();
        properties.setCapacity(3);

        cache = new LRUCacheEngine(properties);
    }

    @Test
    void shouldStoreValue() {

        cache.set("A", "Apple");

        assertEquals(
                "Apple",
                cache.get("A").getValue()
        );
    }

    @Test
    void shouldDeleteValue() {

        cache.set("A", "Apple");

        cache.delete("A");

        assertThrows(
                KeyNotFoundException.class,
                () -> cache.get("A")
        );
    }

    @Test
    void shouldCheckExists() {

        cache.set("A", "Apple");

        assertTrue(cache.exists("A"));

        assertFalse(cache.exists("B"));
    }

    @Test
    void shouldClearCache() {

        cache.set("A", "Apple");
        cache.set("B", "Ball");

        cache.clear();

        assertEquals(0, cache.size());
    }

    @Test
    void shouldReturnCorrectSize() {

        cache.set("A", "Apple");
        cache.set("B", "Ball");

        assertEquals(2, cache.size());
    }

    @Test
    void shouldThrowExceptionWhenKeyNotFound() {

        assertThrows(
                KeyNotFoundException.class,
                () -> cache.get("Unknown")
        );
    }

    @Test
    void shouldEvictLeastRecentlyUsedItem() {

        cache.set("A", "Apple");
        cache.set("B", "Ball");
        cache.set("C", "Cat");

        // Capacity is full.
        // Adding D should evict A.
        cache.set("D", "Dog");

        assertThrows(
                KeyNotFoundException.class,
                () -> cache.get("A")
        );

        assertEquals("Ball", cache.get("B").getValue());
        assertEquals("Cat", cache.get("C").getValue());
        assertEquals("Dog", cache.get("D").getValue());
    }

    @Test
    void shouldMoveRecentlyAccessedKeyToFront() {

        cache.set("A", "Apple");
        cache.set("B", "Ball");
        cache.set("C", "Cat");

        // Access A so it becomes most recently used
        cache.get("A");

        // B should now be the least recently used
        cache.set("D", "Dog");

        assertThrows(
                KeyNotFoundException.class,
                () -> cache.get("B")
        );

        assertEquals("Apple", cache.get("A").getValue());
    }

    @Test
    void shouldExpireKeyAfterTTL() throws InterruptedException {

        cache.set("otp", "123456", 2);

        assertEquals(
                "123456",
                cache.get("otp").getValue()
        );

        Thread.sleep(2500);

        assertThrows(
                KeyNotFoundException.class,
                () -> cache.get("otp")
        );
    }

    @Test
    void shouldCleanupExpiredEntries() throws InterruptedException {

        cache.set("otp", "123456", 1);

        Thread.sleep(1500);

        cache.cleanupExpiredEntries();

        assertFalse(cache.exists("otp"));
    }

}