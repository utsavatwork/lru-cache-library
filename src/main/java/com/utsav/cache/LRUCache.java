package com.utsav.cache;

import java.util.ArrayList;
import java.util.HashMap;
import com.utsav.utils.LinkedList;
import com.utsav.utils.Node;

import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class LRUCache<K, V> {
  private final int capacity;
  private final Map<K, Node<K, V>> index;
  private final ReentrantLock lock = new ReentrantLock();
  private final LinkedList<K, V> list;

  public LRUCache(int capacity) {
    if (capacity <= 0) {
      throw new IllegalArgumentException("capacity must be > 0");
    }
    this.capacity = capacity;
    this.index = new HashMap<>(capacity * 2);
    this.list = new LinkedList<K, V>();
  }

  public V get(K key) {
    lock.lock();
    try {
      Node<K, V> node = index.get(key);
      if (node == null) {
        return null;
      }
      list.moveToFront(node);
      return node.value;
    } finally {
      lock.unlock();
    }
  }

  public void put(K key, V value) {
    lock.lock();
    try {
      Node<K, V> existing = index.get(key);
      if (existing != null) {
        existing.value = value;
        list.moveToFront(existing);
        return;
      }

      Node<K, V> created = new Node<>(key, value);
      list.addToFront(created);
      index.put(key, created);

      if (index.size() > capacity) {
        Node<K, V> evicted = list.removeFromTail();
        if (evicted != null) {
          index.remove(evicted.key);
        }
      }
    } finally {
      lock.unlock();
    }
  }

  public V remove(K key) {
    lock.lock();
    try {
      Node<K, V> node = index.remove(key);
      if (node == null) {
        return null;
      }
      list.remove(node);
      return node.value;
    } finally {
      lock.unlock();
    }
  }

  public int size() {
    lock.lock();
    try {
      return index.size();
    } finally {
      lock.unlock();
    }
  }

  public boolean containsKey(K key) {
    lock.lock();
    try {
      return index.containsKey(key);
    } finally {
      lock.unlock();
    }
  }

  public int capacity() {
    return capacity;
  }

  public List<K> keysMostRecentFirst() {
    lock.lock();
    try {
      List<K> keys = new ArrayList<>(index.size());
      Node<K, V> current = list.getHead();
      while (current != null) {
        keys.add(current.key);
        current = current.next;
      }
      return keys;
    } finally {
      lock.unlock();
    }
  }
}
