/*
 * Problem   : LRU cache (IMPORTANT)
 * Sheets    : Striver A2Z #227 (Step 9.4: Implementation Problems) · Love Babbar 450 #298 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/lru-cache/
 *
 * QUESTION
 * Design an LRU (least recently used) cache with get(key) and put(key, value) in O(1); when full, evict the least recently used key. Love Babbar #240 is the same idea as an operating-system page-replacement count: how many page faults occur for a reference string with c frames.
 *
 * APPROACH
 * HashMap from key to a node of a doubly linked list ordered by recency (head = most recent). get moves the node to the front; put inserts at the front and evicts the node before the tail sentinel when over capacity. (Java's LinkedHashMap with accessOrder = true does this internally.)
 *
 * COMPLEXITY: get / put O(1); Space O(capacity)
 *
 * Run: java Q049_LRUCache.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q049_LRUCache {
    static class LRU {
        private static class Node { int key, val; Node prev, next; Node(int k, int v) { key = k; val = v; } }
        private final int cap;
        private final Map<Integer, Node> map = new HashMap<>();
        private final Node head = new Node(0, 0), tail = new Node(0, 0);
        LRU(int capacity) { cap = capacity; head.next = tail; tail.prev = head; }
        private void unlink(Node n) { n.prev.next = n.next; n.next.prev = n.prev; }
        private void addFront(Node n) { n.next = head.next; n.prev = head; head.next.prev = n; head.next = n; }
        int get(int key) {
            Node n = map.get(key);
            if (n == null) return -1;
            unlink(n);
            addFront(n);
            return n.val;
        }
        void put(int key, int value) {
            Node n = map.get(key);
            if (n != null) { n.val = value; unlink(n); addFront(n); return; }
            if (map.size() == cap) { Node lru = tail.prev; unlink(lru); map.remove(lru.key); }
            n = new Node(key, value);
            map.put(key, n);
            addFront(n);
        }
    }

    static int pageFaults(int[] pages, int frames) {
        LRU cache = new LRU(frames);
        int faults = 0;
        for (int p : pages) if (cache.get(p) == -1) { faults++; cache.put(p, 1); }
        return faults;
    }

    public static void main(String[] args) {
        LRU c = new LRU(2);
        c.put(1, 1); c.put(2, 2);
        check(c.get(1), 1);
        c.put(3, 3);                                     // evicts key 2
        check(c.get(2), -1);
        c.put(4, 4);                                     // evicts key 1
        check(c.get(1), -1);
        check(c.get(3), 3);
        check(c.get(4), 4);
        check(pageFaults(new int[]{7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2}, 4), 6);
        check(pageFaults(new int[]{5, 0, 1, 3, 2, 4, 1, 0, 5}, 4), 8);
    }

    // ===== test helper: prints each result and stops with an error if an answer is wrong =====
    static void check(Object got, Object expected) {
        String g = show(got), e = show(expected);
        if (!g.equals(e)) throw new AssertionError("expected " + e + " but got " + g);
        System.out.println("  -> " + g + "   [OK]");
    }
    static void checkNear(double got, double expected) {
        if (Math.abs(got - expected) > 1e-6 * Math.max(1, Math.abs(expected))) throw new AssertionError("expected " + expected + " but got " + got);
        System.out.println("  -> " + got + "   [OK]");
    }
    static String show(Object o) {
        if (o == null) return "null";
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof long[] a) return Arrays.toString(a);
        if (o instanceof double[] a) return Arrays.toString(a);
        if (o instanceof char[] a) return Arrays.toString(a);
        if (o instanceof boolean[] a) return Arrays.toString(a);
        if (o instanceof Object[] a) return Arrays.deepToString(a);
        return String.valueOf(o);
    }
}
