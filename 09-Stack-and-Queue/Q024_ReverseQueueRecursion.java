/*
 * Problem   : Reverse a Queue using recursion
 * Sheets    : Love Babbar 450 #299 (Stacks & Queues)
 *
 * QUESTION
 * Reverse a queue using recursion (no other data structure).
 *
 * APPROACH
 * Remove the front element, reverse the rest recursively, then add the removed element at the back.
 *
 * COMPLEXITY: Time O(n), Space O(n) recursion
 *
 * Run: java Q024_ReverseQueueRecursion.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_ReverseQueueRecursion {
    static void reverse(Queue<Integer> q) {
        if (q.isEmpty()) return;
        int x = q.poll();
        reverse(q);
        q.offer(x);
    }

    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>(List.of(4, 3, 1, 10, 2, 6));
        reverse(q);
        check(new ArrayList<>(q), List.of(6, 2, 10, 1, 3, 4));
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
