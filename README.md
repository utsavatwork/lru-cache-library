# Thread-Safe LRU Cache (Java)

Starter implementation for learning Java concurrency with a practical data structure.

## What is included
- `LRUCache<K, V>` using:
  - `HashMap` for O(1) key lookup
  - doubly linked list for O(1) LRU ordering
  - `ReentrantLock` for thread safety
- JUnit 5 tests with:
  - LRU eviction checks
  - update/recency checks
  - concurrent access stress test

## Project structure
- `src/main/java/com/utsav/cache/LRUCache.java`
- `src/test/java/com/utsav/cache/LRUCacheTest.java`

## Run tests (Gradle)
```bash
./gradlew test
```

## Compile only (fallback without Gradle)
```bash
mkdir -p out
javac -d out $(find src/main -name '*.java')
```

## Next exercises
1. Add `getOrDefault` and `clear`.
2. Add `peekLeastRecentlyUsed`.
3. Benchmark lock contention with 2, 4, 8, 16 threads.
4. Build a second version with `ConcurrentHashMap` + segmented locks and compare throughput.
