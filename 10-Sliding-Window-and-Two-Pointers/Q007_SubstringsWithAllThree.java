/*
 * Problem   : Number of substring containing all three characters
 * Sheets    : Striver A2Z #235 (Step 10.1: Medium Problems)
 * Practice  : https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/
 *
 * QUESTION
 * Count substrings of a string over {a, b, c} that contain at least one of each letter.
 *
 * APPROACH
 * For every end index r, track the last positions of a, b and c. Every start ≤ min(last) gives a valid substring, so add min(last) + 1.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q007_SubstringsWithAllThree.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_SubstringsWithAllThree {
    static int numberOfSubstrings(String s) {
        int[] last = {-1, -1, -1};
        int count = 0;
        for (int r = 0; r < s.length(); r++) {
            last[s.charAt(r) - 'a'] = r;
            count += 1 + Math.min(last[0], Math.min(last[1], last[2]));
        }
        return count;
    }

    public static void main(String[] args) {
        check(numberOfSubstrings("abcabc"), 10);
        check(numberOfSubstrings("aaacb"), 3);
        check(numberOfSubstrings("abc"), 1);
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
