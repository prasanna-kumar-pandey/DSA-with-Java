/*
 * Problem   : Minimum number of swaps for bracket balancing.
 * Sheets    : Love Babbar 450 #76 (String)
 *
 * QUESTION
 * A string of n '[' and n ']' must be balanced by swapping adjacent characters. Find the minimum number of swaps.
 *
 * APPROACH
 * Scan left to right tracking `imbalance` = closings seen minus openings seen when positive. When an '[' arrives while imbalance > 0, it must move left past `imbalance` unmatched ']' — add imbalance to the answer and reduce it by one.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q030_MinSwapsBracketBalancing.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_MinSwapsBracketBalancing {
    static int minimumSwaps(String s) {
        int open = 0, close = 0, imbalance = 0, swaps = 0;
        for (char c : s.toCharArray()) {
            if (c == '[') {
                open++;
                if (imbalance > 0) { swaps += imbalance; imbalance--; }
            } else {
                close++;
                imbalance = close - open;
            }
        }
        return swaps;
    }

    public static void main(String[] args) {
        check(minimumSwaps("[]][]["), 2);
        check(minimumSwaps("[[][]]"), 0);
        check(minimumSwaps("]]][[["), 6);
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
