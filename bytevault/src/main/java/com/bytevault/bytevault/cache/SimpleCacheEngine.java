package com.bytevault.bytevault.cache;


import com.bytevault.bytevault.exception.KeyNotFoundException;
import com.bytevault.bytevault.model.CacheEntry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class SimpleCacheEngine implements CacheEngine {

    private final Map<String, CacheEntry<?>> cache = new HashMap<>();

    @Override
    public void set(String key, Object value) {

        cache.put(key, new CacheEntry<>(value));

        log.info("Stored key : {}", key);

    }

    @Override
    public CacheEntry<?> get(String key) {

        CacheEntry<?> entry = cache.get(key);

        if (entry == null) {
            throw new KeyNotFoundException(key);
        }

        log.info("Retrieved key : {}", key);

        return entry;
    }

    @Override
    public void delete(String key) {

        cache.remove(key);

        log.info("Deleted key : {}", key);

    }

    @Override
    public boolean exists(String key) {

        return cache.containsKey(key);

    }

    @Override
    public void clear() {

        cache.clear();

        log.info("Cache cleared.");

    }

    @Override
    public int size() {

        return cache.size();

    }

}