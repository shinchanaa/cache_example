package co.example.com;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

import java.util.concurrent.TimeUnit;

public class CaffeineCacheDemo {
    public static void main(String[] args) throws InterruptedException {
        Cache<String, String> cache = Caffeine.newBuilder()
                .expireAfterWrite(3, TimeUnit.SECONDS) // TTL: 3 seconds
                .maximumSize(100)                      // max entries
                .build();

        cache.put("user1", "Alice");
        System.out.println("Get user1: " + cache.getIfPresent("user1")); // Alice

        Thread.sleep(4000);
        System.out.println("Get user1 after 4s: " + cache.getIfPresent("user1")); // null (expired)
    }
}
