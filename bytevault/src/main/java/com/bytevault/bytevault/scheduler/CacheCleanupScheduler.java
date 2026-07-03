package com.bytevault.bytevault.scheduler;

import com.bytevault.bytevault.cache.CacheEngine;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Component
public class CacheCleanupScheduler {

    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

    public CacheCleanupScheduler(CacheEngine cacheEngine) {

        scheduler.scheduleAtFixedRate(
                cacheEngine::cleanupExpiredEntries,
                5,
                5,
                TimeUnit.SECONDS
        );
    }

    @PreDestroy
    public void shutdown() {

        scheduler.shutdown();

    }
}