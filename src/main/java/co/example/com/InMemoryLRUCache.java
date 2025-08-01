package co.example.com;

import java.util.LinkedHashMap;
import java.util.Map;

public class InMemoryLRUCache<K, V> {


    private class CacheEntry {
        V value;
        long expiryTime;

        CacheEntry(V value, long ttlInMillis) {
            this.value = value;
            this.expiryTime = System.currentTimeMillis() + ttlInMillis;
        }

        boolean isExpired() {
            return System.currentTimeMillis() > expiryTime;
        }
    }

    private final Map<K, CacheEntry> cache;

    public InMemoryLRUCache(int maxSize) {
        this.cache = new LinkedHashMap<K, CacheEntry>(maxSize, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<K, CacheEntry> eldest) {
                return size() > maxSize || (eldest.getValue() != null && eldest.getValue().isExpired());
            }
        };
    }

    public synchronized void put(K key, V value, long ttlInMillis) {
        cache.put(key, new CacheEntry(value, ttlInMillis));
    }

    public synchronized V get(K key) {
        CacheEntry entry = cache.get(key);
        if (entry == null || entry.isExpired()) {
            cache.remove(key);
            return null;
        }
        return entry.value;
    }

    public synchronized void remove(K key) {
        cache.remove(key);
    }

    public synchronized void clear() {
        cache.clear();
    }
}