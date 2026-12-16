/*
 * Problem   : LFU cache
 * Sheets    : Striver A2Z #228 (Step 9.4: Implementation Problems)
 * Practice  : https://leetcode.com/problems/lfu-cache/
 *
 * QUESTION
 * Design an LFU (least frequently used) cache with O(1) get and put; on ties evict the least recently used among the least frequent keys.
 *
 * APPROACH
 * Map key → (value, frequency) and frequency → LinkedHashSet of keys (keeps recency order). Track minFreq. On access move the key from freq f to f + 1 (and bump minFreq if bucket f became empty and was the minimum). On insert into a full cache evict the first key of bucket minFreq, then set minFreq = 1.
 *
 * COMPLEXITY: get / put O(1) average
 *
 * Run: java Q050_LFUCache.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q050_LFUCache {
    static class LFU {
        private final int cap;
        private int minFreq = 0;
        private final Map<Integer, int[]> kv = new HashMap<>();                 // key -> {value, freq}
        private final Map<Integer, LinkedHashSet<Integer>> buckets = new HashMap<>();
        LFU(int capacity) { cap = capacity; }
        private void touch(int key) {
            int[] e = kv.get(key);
            LinkedHashSet<Integer> b = buckets.get(e[1]);
            b.remove(key);
            if (b.isEmpty()) { buckets.remove(e[1]); if (minFreq == e[1]) minFreq++; }
            e[1]++;
            buckets.computeIfAbsent(e[1], f -> new LinkedHashSet<>()).add(key);
        }
        int get(int key) {
            if (!kv.containsKey(key)) return -1;
            touch(key);
            return kv.get(key)[0];
        }
        void put(int key, int value) {
            if (cap == 0) return;
            if (kv.containsKey(key)) { kv.get(key)[0] = value; touch(key); return; }
            if (kv.size() == cap) {
                LinkedHashSet<Integer> b = buckets.get(minFreq);
                int evict = b.iterator().next();
                b.remove(evict);
                if (b.isEmpty()) buckets.remove(minFreq);
                kv.remove(evict);
            }
            kv.put(key, new int[]{value, 1});
            buckets.computeIfAbsent(1, f -> new LinkedHashSet<>()).add(key);
            minFreq = 1;
        }
    }

    public static void main(String[] args) {
        LFU c = new LFU(2);
        c.put(1, 1); c.put(2, 2);
        check(c.get(1), 1);
        c.put(3, 3);                                     // key 2 has the lowest frequency: evicted
        check(c.get(2), -1);
        check(c.get(3), 3);
        c.put(4, 4);                                     // keys 1 and 3 both have freq 2: 1 is least recent
        check(c.get(1), -1);
        check(c.get(3), 3);
        check(c.get(4), 4);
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
