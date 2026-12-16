/*
 * Problem   : Interleave the first half of the queue with second half
 * Sheets    : Love Babbar 450 #301 (Stacks & Queues)
 *
 * QUESTION
 * Interleave the first half of a queue (even length) with the second half: a1 b1 a2 b2 …
 *
 * APPROACH
 * Move the first half into a helper queue, then alternately take one element from the helper and one from the original front, appending to the back of the original.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q028_InterleaveQueueHalves.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_InterleaveQueueHalves {
    static Queue<Integer> interleave(Queue<Integer> q) {
        int half = q.size() / 2;
        Queue<Integer> first = new ArrayDeque<>();
        for (int i = 0; i < half; i++) first.offer(q.poll());
        while (!first.isEmpty()) { q.offer(first.poll()); q.offer(q.poll()); }
        return q;
    }

    public static void main(String[] args) {
        check(new ArrayList<>(interleave(new ArrayDeque<>(List.of(11, 12, 13, 14, 15, 16, 17, 18, 19, 20)))), List.of(11, 16, 12, 17, 13, 18, 14, 19, 15, 20));
        check(new ArrayList<>(interleave(new ArrayDeque<>(List.of(1, 2, 3, 4)))), List.of(1, 3, 2, 4));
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
