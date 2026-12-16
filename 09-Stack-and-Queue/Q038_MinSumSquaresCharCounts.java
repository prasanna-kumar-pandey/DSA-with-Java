/*
 * Problem   : Minimum sum of squares of character counts in a given string after removing “k” characters.
 * Sheets    : Love Babbar 450 #308 (Stacks & Queues)
 *
 * QUESTION
 * Remove k characters from a string so that the sum of squares of the character counts is minimum.
 *
 * APPROACH
 * Each removal should reduce the currently largest count (that lowers the sum the most). Use a max-heap of counts: pop, decrement, push back, k times.
 *
 * COMPLEXITY: Time O(n + k log 26), Space O(26)
 *
 * Run: java Q038_MinSumSquaresCharCounts.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q038_MinSumSquaresCharCounts {
    static int minValue(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) cnt[c - 'a']++;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for (int c : cnt) if (c > 0) pq.offer(c);
        while (k-- > 0 && !pq.isEmpty()) { int top = pq.poll() - 1; if (top > 0) pq.offer(top); }
        int sum = 0;
        for (int c : pq) sum += c * c;
        return sum;
    }

    public static void main(String[] args) {
        check(minValue("abccc", 1), 6);
        check(minValue("aaab", 2), 2);
        check(minValue("abc", 5), 0);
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
