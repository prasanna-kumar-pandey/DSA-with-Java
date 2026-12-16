/*
 * Problem   : Convert a Sentence into its equivalent mobile numeric keypad sequence.
 * Sheets    : Love Babbar 450 #66 (String)
 *
 * QUESTION
 * Convert an uppercase sentence to the sequence of key presses on an old mobile keypad (e.g. 'B' = "22", 'S' = "7777", space = "0").
 *
 * APPROACH
 * Precompute the press string for each letter from the keypad layout ABC, DEF, GHI, JKL, MNO, PQRS, TUV, WXYZ; map space to "0".
 *
 * COMPLEXITY: Time O(n), Space O(1) table
 *
 * Run: java Q020_SentenceToKeypad.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_SentenceToKeypad {
    static final String[] KEYS = {"ABC", "DEF", "GHI", "JKL", "MNO", "PQRS", "TUV", "WXYZ"};

    static String toKeypad(String s) {
        String[] code = new String[26];
        for (int k = 0; k < KEYS.length; k++)
            for (int p = 0; p < KEYS[k].length(); p++) code[KEYS[k].charAt(p) - 'A'] = String.valueOf(k + 2).repeat(p + 1);
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) sb.append(c == ' ' ? "0" : code[c - 'A']);
        return sb.toString();
    }

    public static void main(String[] args) {
        check(toKeypad("GEEKSFORGEEKS"), "4333355777733366677743333557777");
        check(toKeypad("HELLO WORLD"), "4433555555666096667775553");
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
