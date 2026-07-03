package com.bytevault.bytevault.cache;

import com.bytevault.bytevault.model.CacheEntry;

public interface CacheEngine {

    void set(String key, Object value);

    void set(String key, Object value, long ttlSeconds);

    CacheEntry<?> get(String key);

    void delete(String key);

    boolean exists(String key);

    void clear();

    int size();

    void cleanupExpiredEntries();

}