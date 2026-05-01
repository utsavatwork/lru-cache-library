package com.utsav.cache;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;

class LRUCacheTest {
    @Test
    void basicPutGetEviction() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "one");
        cache.put(2, "two");
        assertEquals("one", cache.get(1));

        cache.put(3, "three");

        assertNull(cache.get(2));
        assertEquals("one", cache.get(1));
        assertEquals("three", cache.get(3));
    }

    @Test
    void updateMovesToFront() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "one");
        cache.put(2, "two");
        cache.put(1, "ONE");

        cache.put(3, "three");

        assertEquals("ONE", cache.get(1));
        assertNull(cache.get(2));
        assertEquals(2, cache.keysMostRecentFirst().size());
    }

    @Test
    void concurrentAccessStaysBoundedAndSafe() throws InterruptedException {
        final int capacity = 50;
        final int keySpace = 25;
        final int threads = 8;
        final int operationsPerThread = 10_000;
        LRUCache<Integer, Integer> cache = new LRUCache<>(capacity);

        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch done = new CountDownLatch(threads);
        List<Throwable> failures = new ArrayList<>();

        for (int t = 0; t < threads; t++) {
            final int seed = t;
            pool.submit(() -> {
                try {
                    for (int i = 0; i < operationsPerThread; i++) {
                        int key = (seed * 31 + i) % keySpace;
                        cache.put(key, i);
                        Integer value = cache.get(key);
                        if (value == null) {
                            throw new AssertionError("value should not be null after put");
                        }
                    }
                } catch (Throwable th) {
                    synchronized (failures) {
                        failures.add(th);
                    }
                } finally {
                    done.countDown();
                }
            });
        }

        boolean completed = done.await(20, TimeUnit.SECONDS);
        pool.shutdownNow();

        assertTrue(completed, "concurrent test did not complete in time");
        assertTrue(failures.isEmpty(), "concurrent test had failures: " + failures);
        assertTrue(cache.size() <= keySpace, "size must be bounded by key-space in this test");
        assertFalse(cache.keysMostRecentFirst().isEmpty(), "cache should have entries after operations");
    }
}
