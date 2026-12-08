package com.algocoding;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * An LRU (Least Recently Used) Cache with fixed capacity.
 * Guarantees O(1) time complexity for both get and put operations.
 *
 * @param <K> the type of keys maintained by this cache
 * @param <V> the type of mapped values
 *
 * <p>
 *    Rules:
 *   When the cache is full, put of a new key evicts the least
 *   recently used entry.
 *   Both get and put count as a "use" of that key.
 *   Both operations must run in O(1) time.
 * </p>
 *
 * @author bmardanzadeh
 */

public class LRUCache<K, V> {

    private static class Node<K, V> {
        private final K key;
        private V value;
        private Node<K, V> next;
        private Node<K, V> prev;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<K, Node<K, V>> cache;
    private final Node<K, V> head;
    private final Node<K, V> tail;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.head = new Node<>(null, null);
        this.tail = new Node<>(null, null);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    public V get(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        Node<K, V> node = cache.get(key);
        if (node == null) {
            return null;
        }
        moveToHead(node);
        return node.value;
    }

    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        Node<K, V> node = cache.get(key);

        if (node != null) {
            //Key exists, so we move it to the position right after head
            node.value = value;
            moveToHead(node);
        } else {
            // if cache is full remove the oldest
            if (cache.size() >= capacity) {

            // This part can be removed. It's just for printing the map when it's full//////////////////////
                Node<K, V> currentNode = head.next;
                while(currentNode != tail) {
                    System.out.printf("%s ", currentNode.key);
                    currentNode = currentNode.next;

                }
                System.out.println();
            ////////////////////////////////////////////////////////////////////

                Node<K, V> lru = removeTail();
                cache.remove(lru.key);
            }

            Node<K, V> newNode = new Node<>(key, value);
            cache.put(key, newNode);
            addToHead(newNode);
        }
    }

    private void addToHead(Node<K, V> node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node<K, V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void moveToHead(Node<K, V> node) {
        removeNode(node);
        addToHead(node);
    }

    private Node<K, V> removeTail() {
        Node<K, V> lruNode = tail.prev;
        removeNode(lruNode);
        return lruNode;
    }
}
