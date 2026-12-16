/*
 * Problem   : Hashing Theory
 * Sheets    : Striver A2Z #28 (Step 1.6: Learn Basic Hashing)
 * Practice  : https://www.youtube.com/watch?v=KEs5UyBJ39g&amp;t=1394s
 *
 * QUESTION
 * Given an array and many queries "how many times does x appear?", answer each query fast. Also count characters of a string.
 *
 * APPROACH
 * Brute force scans the array for every query: O(n·q). Pre-compute once: for small values use an int array `hash[value]++`; for big values use `HashMap`. Then each query is O(1). Division-method hashing (`key % size`) and collisions (chaining) are what HashMap does inside.
 *
 * COMPLEXITY: Pre-computation O(n), each query O(1) average
 *
 * Run: java Q028_HashingTheory.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_HashingTheory {
    static int[] queriesWithArray(int[] arr, int[] queries) {
        int[] hash = new int[13];                     // values are known to be 0..12
        for (int x : arr) hash[x]++;
        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) ans[i] = queries[i] >= 0 && queries[i] < 13 ? hash[queries[i]] : 0;
        return ans;
    }

    static int[] queriesWithMap(int[] arr, int[] queries) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int x : arr) map.put(x, map.getOrDefault(x, 0) + 1);
        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) ans[i] = map.getOrDefault(queries[i], 0);
        return ans;
    }

    static int[] letterCounts(String s) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) cnt[c - 'a']++;
        return cnt;
    }

    static int bucketOf(int key, int size) { return Math.floorMod(key, size); }   // division-method hash function

    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 1, 3, 12, 3};
        check(queriesWithArray(arr, new int[]{1, 3, 4, 12, 50}), new int[]{2, 3, 0, 1, 0});
        int[] big = {1_000_000_000, -5, 1_000_000_000, 7};
        check(queriesWithMap(big, new int[]{1_000_000_000, -5, 8}), new int[]{2, 1, 0});
        int[] c = letterCounts("banana");
        check(c[0] + "," + c[1] + "," + c[13], "3,1,2");
        check(bucketOf(28, 10) + "," + bucketOf(38, 10) + "," + bucketOf(-3, 10), "8,8,7");   // 28 and 38 collide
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
