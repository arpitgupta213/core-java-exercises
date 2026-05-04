package com.cache.ttl;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ThreadSafeCache<K, V> {
    private final ConcurrentHashMap<K, CacheEntry<V>> cache;
    private final ScheduledExecutorService cleanupExecutor;

    public ThreadSafeCache() {
        this(0);  // No background cleanup by default
    }

    public ThreadSafeCache(long cleanupIntervalMs) {
        this.cache = new ConcurrentHashMap<>();

        if (cleanupIntervalMs > 0) {
            // Background cleanup thread
            this.cleanupExecutor = Executors.newSingleThreadScheduledExecutor(r -> {
                Thread t = new Thread(r, "cache-cleanup");
                t.setDaemon(true);  // Don't prevent JVM shutdown
                return t;
            });
            cleanupExecutor.scheduleAtFixedRate(
                    this::cleanupExpiredEntries,
                    cleanupIntervalMs,
                    cleanupIntervalMs,
                    TimeUnit.MILLISECONDS
            );
        } else {
            this.cleanupExecutor = null;
        }
    }

    public V get(K key) {
        CacheEntry<V> entry = cache.get(key);
        if (entry == null) {
            return null;
        }

        if (entry.isExpired()) {
            // Atomic removal: only remove if entry hasn't been replaced
            // This prevents the put-cleanup race
            cache.remove(key, entry);
            return null;
        }

        return entry.getValue();
    }

    public void put(K key, V value, long ttlMs) {
        cache.put(key, new CacheEntry<>(value, ttlMs));
    }

    public boolean remove(K key) {
        return cache.remove(key) != null;
    }

    public int size() {
        // Note: this includes potentially expired entries
        return cache.size();
    }

    public int activeSize() {
        // Count only non-expired entries
        return (int) cache.values().stream()
                .filter(entry -> !entry.isExpired())
                .count();
    }

    private void cleanupExpiredEntries() {
        for (K key : cache.keySet()) {
            // Use compute for atomic check-and-remove
            // This prevents racing with put operations
            cache.compute(key, (k, entry) -> {
                if (entry != null && entry.isExpired()) {
                    return null;  // Remove by returning null
                }
                return entry;  // Keep non-expired or already-null
            });
        }
    }

    public void shutdown() {
        if (cleanupExecutor != null) {
            cleanupExecutor.shutdown();
            try {
                cleanupExecutor.awaitTermination(5, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        cache.clear();
    }
}
