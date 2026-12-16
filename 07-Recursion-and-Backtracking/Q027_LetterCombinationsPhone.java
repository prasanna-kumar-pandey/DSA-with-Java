/*
 * Problem   : Letter Combinations of a Phone number
 * Sheets    : Striver A2Z #170 (Step 7.2: Subsequences Pattern)
 * Practice  : https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 *
 * QUESTION
 * Given digits 2–9, return all letter combinations they could represent on a phone keypad.
 *
 * APPROACH
 * For the digit at index i, try each of its letters and recurse on i + 1; record when all digits are used.
 *
 * COMPLEXITY: Time O(4ⁿ · n), Space O(n)
 *
 * Run: java Q027_LetterCombinationsPhone.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_LetterCombinationsPhone {
    static final String[] KEYS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    static void solve(String d, int i, StringBuilder cur, List<String> out) {
        if (i == d.length()) { out.add(cur.toString()); return; }
        for (char c : KEYS[d.charAt(i) - '0'].toCharArray()) {
            cur.append(c);
            solve(d, i + 1, cur, out);
            cur.deleteCharAt(cur.length() - 1);
        }
    }

    static List<String> letterCombinations(String digits) {
        List<String> out = new ArrayList<>();
        if (!digits.isEmpty()) solve(digits, 0, new StringBuilder(), out);
        return out;
    }

    public static void main(String[] args) {
        check(letterCombinations("23"), List.of("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"));
        check(letterCombinations(""), List.of());
        check(letterCombinations("79").size(), 16);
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
