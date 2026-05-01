package com.utsav.utils;

public class Node<K, V> {
  public K key;
  public V value;
  public Node<K, V> prev, next;

  public Node(K k, V v) {
    key = k;
    value = v;
  }
}
