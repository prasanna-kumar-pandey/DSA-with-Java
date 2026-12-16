/*
 * Problem   : Find the first non-repeating character from a stream of characters
 * Sheets    : Love Babbar 450 #161 (LinkedList) · Love Babbar 450 #309 (Stacks & Queues)
 *
 * QUESTION
 * Characters arrive one by one. After each character output the first non-repeating character seen so far, or '#'.
 *
 * APPROACH
 * Keep counts and a queue of candidates in arrival order. After each character pop from the front while the front repeats; the front (if any) is the answer. (A doubly linked list + node map gives O(1) deletions too.)
 *
 * COMPLEXITY: Time O(n) amortised, Space O(alphabet)
 *
 * Run: java Q034_FirstNonRepeatingStream.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q034_FirstNonRepeatingStream {
    static String firstNonRepeating(String s) {
        int[] cnt = new int[26];
        Deque<Character> q = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (cnt[c - 'a']++ == 0) q.offer(c);
            while (!q.isEmpty() && cnt[q.peek() - 'a'] > 1) q.poll();
            sb.append(q.isEmpty() ? '#' : q.peek());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        check(firstNonRepeating("aabc"), "a#bb");
        check(firstNonRepeating("zz"), "z#");
        check(firstNonRepeating("aabcbcd"), "a#bbc#d");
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
