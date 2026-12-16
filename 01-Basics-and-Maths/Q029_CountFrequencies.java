/*
 * Problem   : Counting frequencies of array elements
 * Sheets    : Striver A2Z #29 (Step 1.6: Learn Basic Hashing)
 * Practice  : https://takeuforward.org/data-structure/count-frequency-of-each-element-in-the-array/
 *
 * QUESTION
 * Count how many times every element occurs in an array and print each distinct element with its frequency in the order of first appearance.
 *
 * APPROACH
 * Brute force uses a visited array and a nested loop: O(n²). With a `LinkedHashMap` (keeps insertion order) one pass is enough.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q029_CountFrequencies.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_CountFrequencies {
    static Map<Integer, Integer> frequencies(int[] a) {
        Map<Integer, Integer> freq = new LinkedHashMap<>();
        for (int x : a) freq.merge(x, 1, Integer::sum);
        return freq;
    }

    static String bruteForce(int[] a) {
        boolean[] visited = new boolean[a.length];
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a.length; i++) {
            if (visited[i]) continue;
            int count = 1;
            for (int j = i + 1; j < a.length; j++) if (a[j] == a[i]) { visited[j] = true; count++; }
            sb.append(a[i]).append('=').append(count).append(' ');
        }
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        int[] a = {10, 5, 10, 15, 10, 5};
        check(frequencies(a), "{10=3, 5=2, 15=1}");
        check(bruteForce(a), "10=3 5=2 15=1");
        check(frequencies(new int[]{2, 2, 2, 2}), "{2=4}");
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
