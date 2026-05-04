package com.cache.ttl;

public class CacheEntry<V> {
    private final V value;                    // Immutable after construction
    private final long expirationTimeNanos;   // Absolute expiration time

    public CacheEntry(V value, long ttlMs) {
        this.value = value;
        this.expirationTimeNanos = System.nanoTime() + (ttlMs * 1000000);
    }

    public V getValue() {
        return value;  // Safe to call from any thread
    }

    public boolean isExpired() {
        // Simple comparison, no arithmetic needed at read time
        return System.nanoTime() > expirationTimeNanos;
    }

    public long getExpirationTimeNanos() {
        return expirationTimeNanos;
    }
}
