package com.bytevault.bytevault.service;

import com.bytevault.bytevault.cache.CacheEngine;
import com.bytevault.bytevault.model.CacheEntry;
import org.springframework.stereotype.Service;

@Service
public class CacheServiceImpl implements CacheService {

    private final CacheEngine cacheEngine;

    public CacheServiceImpl(CacheEngine cacheEngine) {
        this.cacheEngine = cacheEngine;
    }

    @Override
    public void set(String key, Object value) {
        cacheEngine.set(key, value);
    }

    @Override
    public CacheEntry<?> get(String key) {
        return cacheEngine.get(key);
    }

    @Override
    public void delete(String key) {
        cacheEngine.delete(key);
    }

    @Override
    public boolean exists(String key) {
        return cacheEngine.exists(key);
    }

    @Override
    public void clear() {
        cacheEngine.clear();
    }

    @Override
    public int size() {
        return cacheEngine.size();
    }
}