package com.bytevault.bytevault.service;

import com.bytevault.bytevault.model.CacheEntry;

public interface CacheService {

    void set(String key, Object value);

    void set(String key, Object value, long ttlSeconds);

    CacheEntry<?> get(String key);

    void delete(String key);

    boolean exists(String key);

    void clear();

    int size();

}