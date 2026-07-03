package com.bytevault.bytevault.cache;

import com.bytevault.bytevault.config.CacheProperties;
import com.bytevault.bytevault.datastructures.DoublyLinkedList;
import com.bytevault.bytevault.datastructures.Node;
import com.bytevault.bytevault.exception.KeyNotFoundException;
import com.bytevault.bytevault.model.CacheEntry;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Component
public class LRUCacheEngine implements CacheEngine {

    private final Map<String, Node> cache = new ConcurrentHashMap<>();

    private final DoublyLinkedList list = new DoublyLinkedList();

    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    private final int capacity;

    public LRUCacheEngine(CacheProperties properties) {
        this.capacity = properties.getCapacity();
    }

    @Override
    public void set(String key, Object value) {
        set(key, value, 0);
    }

    @Override
    public void set(String key, Object value, long ttlSeconds) {
        lock.writeLock().lock();

        try {

            long expirationTime = ttlSeconds > 0
                    ? System.currentTimeMillis() + ttlSeconds * 1000
                    : 0;

            CacheEntry<Object> entry = CacheEntry.<Object>builder()
                    .value(value)
                    .expirationTime(expirationTime)
                    .build();

            if (cache.containsKey(key)) {

                Node node = cache.get(key);

                node.setValue(entry);

                list.moveToFront(node);

                return;
            }

            if (cache.size() >= capacity) {

                Node lru = list.removeLast();

                if (lru != null) {
                    cache.remove(lru.getKey());
                }
            }

            Node node = new Node(key, entry);

            list.addFirst(node);

            cache.put(key, node);

        } finally {

            lock.writeLock().unlock();

        }
    }

    @Override
    public CacheEntry<?> get(String key) {

        lock.writeLock().lock();

        try {

            Node node = cache.get(key);

            if (node == null) {
                throw new KeyNotFoundException(key);
            }

            if (node.getValue().isExpired()) {

                list.remove(node);

                cache.remove(key);

                throw new KeyNotFoundException(key);
            }

            list.moveToFront(node);

            return node.getValue();

        } finally {

            lock.writeLock().unlock();

        }
    }

    @Override
    public void delete(String key) {

        lock.writeLock().lock();

        try {

            Node node = cache.remove(key);

            if (node != null) {
                list.remove(node);
            }

        } finally {

            lock.writeLock().unlock();

        }
    }

    @Override
    public boolean exists(String key) {

        return cache.containsKey(key);

    }

    @Override
    public void clear() {

        lock.writeLock().lock();

        try {

            cache.clear();

            while (list.removeLast() != null) {
                // Remove all nodes
            }

        } finally {

            lock.writeLock().unlock();

        }
    }

    @Override
    public int size() {

        return cache.size();

    }

    @Override
    public void cleanupExpiredEntries() {

        lock.writeLock().lock();

        try {

            for (String key : cache.keySet()) {

                Node node = cache.get(key);

                if (node != null && node.getValue().isExpired()) {

                    list.remove(node);

                    cache.remove(key);

                }
            }

        } finally {

            lock.writeLock().unlock();

        }
    }
}