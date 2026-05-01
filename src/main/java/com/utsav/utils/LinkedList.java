package com.utsav.utils;

import static com.utsav.utils.IOStream.print;

public class LinkedList<K, V> implements LinkedListInterface<K, V> {
  private static Logger log = LoggerFactory.getLogger(LinkedList.class);
  
  private Node<K, V> head, tail;

  public LinkedList() {}

  public LinkedList(Node<K, V> head) {
    if (head != null) this.head = this.tail = head;
  }

  public Node<K, V> getHead() {
    return head;
  }

  public Node<K, V> getTail() {
    return tail;
  }

  @Override
  public Node<K, V> add(Node<K, V> node) {
    if (node == null) {
      throw new IllegalArgumentException("Attempt to add null node.");
    }

    if (this.tail == null) {
      this.head = this.tail = node;
    } else {
      this.tail.next = node;
      node.prev = this.tail;
      node.next = null;
      this.tail = node;
    }

    log.info("New node added to LinkedList.");
    return this.head;
  }

  @Override
  public Node<K, V> removeFromTail() {
    Node<K, V> targetNode = this.tail;

    if (targetNode != null) {
      Node<K, V> prvToTail = targetNode.prev;
      
      // If previous to tail is null, this implies that there is only one node in the list
      // which is equals to both head and tail.
      if (prvToTail == null) {
        this.head = this.tail = null;
      } else {
        this.tail.prev = null;
        this.tail.next = null;

        prvToTail.next = null;
        this.tail = prvToTail;
      }
    }

    return targetNode;
  }

  @Override
  public Node<K, V> remove(Node<K, V> node) {
    if (node == null) {
      throw new IllegalArgumentException("Attempt to operate on null node.");
    }

    // If it is the only node in the list.
    if (node == this.head && node == this.tail) {
      this.head = this.tail = null;
      node.prev = null;
      node.next = null;
      return node;
    }

    if (node == this.head) {
      Node<K, V> nextToHead = this.head.next;
      this.head.next = null;
      this.head = nextToHead;
      if (this.head != null) {
        this.head.prev = null;
      }
      node.prev = null;
      node.next = null;
      return node;
    }

    if (node == this.tail) {
      return removeFromTail();
    }

    Node<K, V> prvToTarget = node.prev;
    Node<K, V> nxtToTarget = node.next;

    prvToTarget.next = nxtToTarget;
    nxtToTarget.prev = prvToTarget;

    node.prev = null;
    node.next = null;

    return node;
  }

  @Override
  public Node<K, V> moveToFront(Node<K, V> node) {
    if (node == null) {
      throw new IllegalArgumentException("Attempt to operate on null node.");
    }

    if (node == this.head) {
      return this.head;
    }

    if (this.head == null) {
      this.head = this.tail = node;
      node.prev = null;
      node.next = null;
      return this.head;
    }

    Node<K, V> detachedNode = remove(node);

    detachedNode.next = this.head;
    detachedNode.prev = null;
    this.head.prev = detachedNode;
    this.head = detachedNode;

    return this.head;
  }

  public Node<K, V> addToFront(Node<K, V> node) {
    if (node == null) {
      throw new IllegalArgumentException("Attempt to add null node.");
    }

    if (this.head == null) {
      node.prev = null;
      node.next = null;
      this.head = this.tail = node;
      return this.head;
    }

    node.next = this.head;
    node.prev = null;
    this.head.prev = node;
    this.head = node;

    return this.head;
  }

  @Override
  public void display() {
    if (this.head == null) return;

    Node<K, V> tmp = this.head;
    while (tmp != null) {
      print("[" + tmp.key + " : " + tmp.value + "]  ");
      tmp = tmp.next;
    }
  }

  @Override
  public int size() {
    if (this.head == null) return 0;

    Node<K, V> tmp = this.head;
    int count = 0;
    while (tmp != null) {
      tmp = tmp.next;
      count++;
    }

    return count;
  }
  
}
