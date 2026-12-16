/*
 * Problem   : Roman Number to Integer and vice versa
 * Sheets    : Striver A2Z #117 (Step 5.2: Medium String Problems) · Love Babbar 450 #72 (String)
 * Practice  : https://leetcode.com/problems/roman-to-integer/
 *
 * QUESTION
 * Convert a Roman numeral to an integer, and an integer (1..3999) to a Roman numeral.
 *
 * APPROACH
 * Roman → int: add each symbol's value, but subtract it when a larger symbol follows (IV = 4, CM = 900). Int → Roman: greedily take the largest of the 13 values (1000, 900, 500, 400, …, 4, 1) that fits.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q019_RomanToInteger.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_RomanToInteger {
    static int value(char c) {
        return switch (c) { case 'I' -> 1; case 'V' -> 5; case 'X' -> 10; case 'L' -> 50; case 'C' -> 100; case 'D' -> 500; case 'M' -> 1000; default -> 0; };
    }

    static int romanToInt(String s) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int v = value(s.charAt(i));
            if (i + 1 < s.length() && v < value(s.charAt(i + 1))) total -= v; else total += v;
        }
        return total;
    }

    static String intToRoman(int num) {
        int[] vals = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] syms = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vals.length; i++) while (num >= vals[i]) { num -= vals[i]; sb.append(syms[i]); }
        return sb.toString();
    }

    public static void main(String[] args) {
        check(romanToInt("III"), 3);
        check(romanToInt("LVIII"), 58);
        check(romanToInt("MCMXCIV"), 1994);
        check(intToRoman(1994), "MCMXCIV");
        check(intToRoman(3749), "MMMDCCXLIX");
        for (int i = 1; i < 4000; i++) if (romanToInt(intToRoman(i)) != i) throw new AssertionError(i);
        System.out.println("  all numbers 1..3999 survive a round trip   [OK]");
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
