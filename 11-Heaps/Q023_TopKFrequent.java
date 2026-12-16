/*
 * Problem   : K most frequent elements
 * Sheets    : Striver A2Z #257 (Step 11.3: Hard Problems)
 * Practice  : https://leetcode.com/problems/top-k-frequent-elements/
 *
 * QUESTION
 * Return the k most frequent elements.
 *
 * APPROACH
 * Count with a HashMap, then bucket sort: bucket[f] lists the elements with frequency f; read buckets from high to low until k elements are collected.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q023_TopKFrequent.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_TopKFrequent {
    static List<Integer> topKFrequent(int[] a, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : a) cnt.merge(x, 1, Integer::sum);
        List<List<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i <= a.length; i++) bucket.add(new ArrayList<>());
        cnt.forEach((v, f) -> bucket.get(f).add(v));
        List<Integer> res = new ArrayList<>();
        for (int f = a.length; f > 0 && res.size() < k; f--) {
            List<Integer> b = bucket.get(f);
            Collections.sort(b);
            for (int v : b) if (res.size() < k) res.add(v);
        }
        return res;
    }

    public static void main(String[] args) {
        check(topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2), List.of(1, 2));
        check(topKFrequent(new int[]{1}, 1), List.of(1));
        check(topKFrequent(new int[]{4, 4, 5, 5, 5, 6}, 1), List.of(5));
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
