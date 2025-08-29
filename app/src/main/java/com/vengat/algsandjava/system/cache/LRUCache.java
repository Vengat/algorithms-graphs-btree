package com.vengat.algsandjava.system.cache;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class LRUCache {

    // LRU Cache is a combination of Queue and hashmap
    // Hash will have the index of the queue of the element to be accessed
    // Queue will have the elements in the order of their access

    private int capacity;
    private Map<Integer, Object> cache;
    private Queue<Object> queue;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>(capacity);
        this.queue = new LinkedList<>();
    }

}
