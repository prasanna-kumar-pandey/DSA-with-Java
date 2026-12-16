/*
 * Problem   : Write a program to find the smallest window that contains all characters of string itself.
 * Sheets    : Love Babbar 450 #79 (String)
 *
 * QUESTION
 * Find the length of the smallest window of a string that contains every distinct character of the string.
 *
 * APPROACH
 * Sliding window with character counts: expand right; once the window holds all distinct characters, shrink from the left while it still does, recording the minimum length.
 *
 * COMPLEXITY: Time O(n), Space O(alphabet)
 *
 * Run: java Q032_SmallestWindowAllDistinct.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_SmallestWindowAllDistinct {
    static int findSubString(String s) {
        int distinct = (int) s.chars().distinct().count();
        int[] cnt = new int[128];
        int have = 0, best = Integer.MAX_VALUE;
        for (int l = 0, r = 0; r < s.length(); r++) {
            if (cnt[s.charAt(r)]++ == 0) have++;
            while (have == distinct) {
                best = Math.min(best, r - l + 1);
                if (--cnt[s.charAt(l++)] == 0) have--;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        check(findSubString("aabcbcdbca"), 4);
        check(findSubString("aaab"), 2);
        check(findSubString("GEEKSGEEKSFOR"), 8);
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
