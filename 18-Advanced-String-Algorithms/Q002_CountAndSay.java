/*
 * Problem   : Count and say
 * Sheets    : Striver A2Z #447 (Step 18.1: Hard Problems) · Love Babbar 450 #53 (String)
 * Practice  : https://leetcode.com/problems/count-and-say/
 *
 * QUESTION
 * countAndSay(1) = "1"; each next term reads the previous term aloud ("21" → "one 2, one 1" → "1211"). Return the n-th term.
 *
 * APPROACH
 * Simulate: group equal consecutive digits and append count + digit.
 *
 * COMPLEXITY: Time O(total length of all terms), Space O(length)
 *
 * Run: java Q002_CountAndSay.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_CountAndSay {
    static String countAndSay(int n) {
        String s = "1";
        for (int k = 1; k < n; k++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); ) {
                int j = i;
                while (j < s.length() && s.charAt(j) == s.charAt(i)) j++;
                sb.append(j - i).append(s.charAt(i));
                i = j;
            }
            s = sb.toString();
        }
        return s;
    }

    public static void main(String[] args) {
        check(countAndSay(1), "1");
        check(countAndSay(4), "1211");
        check(countAndSay(6), "312211");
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
