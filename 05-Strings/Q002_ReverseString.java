/*
 * Problem   : Reverse a String
 * Sheets    : Love Babbar 450 #47 (String)
 *
 * QUESTION
 * Reverse a string (character array) in place.
 *
 * APPROACH
 * Swap characters from both ends moving inwards.
 *
 * COMPLEXITY: Time O(n), Space O(1) on the char array
 *
 * Run: java Q002_ReverseString.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_ReverseString {
    static void reverse(char[] s) {
        for (int i = 0, j = s.length - 1; i < j; i++, j--) { char t = s[i]; s[i] = s[j]; s[j] = t; }
    }

    public static void main(String[] args) {
        char[] s = "hello".toCharArray();
        reverse(s);
        check(new String(s), "olleh");
        char[] e = {};
        reverse(e);
        check(new String(e), "");
        check(new StringBuilder("Prasanna").reverse().toString(), "annasarP");   // library way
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
