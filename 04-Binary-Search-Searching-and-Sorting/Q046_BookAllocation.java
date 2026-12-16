/*
 * Problem   : Book Allocation Problem
 * Sheets    : Striver A2Z #102 (Step 4.3: Find Answers by BS in Search Space) · Love Babbar 450 #114 (Searching & Sorting)
 *
 * QUESTION
 * Allocate n books (pages[i]) to m students: each student gets at least one book, books given to a student are contiguous, every book is allocated. Minimise the maximum pages any student gets; -1 if m > n.
 *
 * APPROACH
 * Binary search the maximum pages between max(pages) and Σpages. For a limit, count students greedily (start a new student when adding the book would exceed the limit). If that count ≤ m the limit is feasible.
 *
 * COMPLEXITY: Time O(n log Σpages), Space O(1)
 *
 * Run: java Q046_BookAllocation.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q046_BookAllocation {
    static int students(int[] p, long limit) {
        int count = 1;
        long load = 0;
        for (int x : p) {
            if (load + x > limit) { count++; load = 0; }
            load += x;
        }
        return count;
    }

    static long allocate(int[] p, int m) {
        if (m > p.length) return -1;
        long lo = Arrays.stream(p).max().getAsInt(), hi = Arrays.stream(p).asLongStream().sum(), ans = hi;
        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;
            if (students(p, mid) <= m) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(allocate(new int[]{12, 34, 67, 90}, 2), 113L);
        check(allocate(new int[]{25, 46, 28, 49, 24}, 4), 71L);
        check(allocate(new int[]{15, 17, 20}, 5), -1L);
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
