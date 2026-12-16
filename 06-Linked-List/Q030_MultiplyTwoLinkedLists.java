/*
 * Problem   : Multiply 2 no. represented by LL
 * Sheets    : Love Babbar 450 #157 (LinkedList)
 *
 * QUESTION
 * Two numbers are given as linked lists of digits (most significant first). Return their product modulo 1e9+7.
 *
 * APPROACH
 * Convert each list to its value modulo 1e9+7 (num = num·10 + digit, reduced at each step), then multiply modulo 1e9+7.
 *
 * COMPLEXITY: Time O(n + m), Space O(1)
 *
 * Run: java Q030_MultiplyTwoLinkedLists.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_MultiplyTwoLinkedLists {
    static class Node { int val; Node next; Node(int v) { val = v; } }
    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }

    static long multiply(Node a, Node b) {
        long mod = 1_000_000_007L, x = 0, y = 0;
        for (; a != null; a = a.next) x = (x * 10 + a.val) % mod;
        for (; b != null; b = b.next) y = (y * 10 + b.val) % mod;
        return x * y % mod;
    }

    public static void main(String[] args) {
        check(multiply(build(3, 2), build(2)), 64L);
        check(multiply(build(1, 0, 0), build(1, 0)), 1000L);
        check(multiply(build(9, 9, 9, 9, 9, 9, 9, 9, 9, 9), build(9, 9, 9, 9, 9, 9, 9, 9, 9, 9)),
              java.math.BigInteger.TEN.pow(10).subtract(java.math.BigInteger.ONE).pow(2).mod(java.math.BigInteger.valueOf(1_000_000_007L)).longValue());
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
