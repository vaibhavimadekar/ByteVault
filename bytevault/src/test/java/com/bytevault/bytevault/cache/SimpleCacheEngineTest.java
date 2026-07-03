package com.bytevault.bytevault.cache;

import com.bytevault.bytevault.exception.KeyNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleCacheEngineTest {

    private SimpleCacheEngine cache;

    @BeforeEach
    void setUp() {
        cache = new SimpleCacheEngine();
    }

    @Test
    void shouldStoreValue() {

        cache.set("name", "Vaibhavi");

        assertEquals(
                "Vaibhavi",
                cache.get("name").getValue()
        );
    }

    @Test
    void shouldDeleteValue() {

        cache.set("name", "Vaibhavi");

        cache.delete("name");

        assertThrows(
                KeyNotFoundException.class,
                () -> cache.get("name")
        );
    }

    @Test
    void shouldCheckExists() {

        cache.set("name", "Vaibhavi");

        assertTrue(cache.exists("name"));

        assertFalse(cache.exists("city"));
    }

    @Test
    void shouldClearCache() {

        cache.set("a", 1);
        cache.set("b", 2);

        cache.clear();

        assertEquals(0, cache.size());
    }

    @Test
    void shouldReturnCorrectSize() {

        cache.set("a", 1);
        cache.set("b", 2);

        assertEquals(2, cache.size());
    }

    @Test
    void shouldThrowExceptionWhenKeyNotFound() {

        assertThrows(
                KeyNotFoundException.class,
                () -> cache.get("unknown")
        );
    }

}