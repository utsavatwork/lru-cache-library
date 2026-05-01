package com.utsav.utils;

public interface LinkedListInterface<K, V> {
  Node<K, V> add(Node<K, V> node);
  
  Node<K, V> removeFromTail();
  
  Node<K, V> remove(Node<K, V> node);
   
  Node<K, V> moveToFront(Node<K, V> node);

  void display();

  int size();
}