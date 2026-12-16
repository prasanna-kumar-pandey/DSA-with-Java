/*
 * Problem   : What are arrays, strings?
 * Sheets    : Striver A2Z #5 (Step 1.1: Things to Know in C++/Java/Python or any language)
 *
 * QUESTION
 * Understand arrays (fixed-size, same type, index from 0) and strings (immutable sequences of characters) and their most used operations.
 *
 * APPROACH
 * Array access is O(1) by index. `String` is immutable: every `+` makes a new string, so build long strings with `StringBuilder` (O(n) total instead of O(n²)). `s.charAt(i)`, `s.length()`, `s.substring(i, j)` (j excluded), `s.toCharArray()`, `String.valueOf(chars)`.
 *
 * COMPLEXITY: Access O(1); building a string of n characters with StringBuilder O(n)
 *
 * Run: java Q005_ArraysAndStrings.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_ArraysAndStrings {
    public static void main(String[] args) {
        int[] marks = {72, 88, 95, 61};
        int sum = 0;
        for (int m : marks) sum += m;
        check(sum, 316);
        check(marks.length, 4);
        int[][] grid = new int[3][4];
        grid[1][2] = 7;
        check(grid[1][2] + grid[0][0], 7);
        String s = "Kurukshetra";
        check(s.length(), 11);
        check(s.charAt(0), 'K');
        check(s.substring(0, 4), "Kuru");
        check(s.indexOf("shet"), 5);
        check(s.toUpperCase(), "KURUKSHETRA");
        char[] c = s.toCharArray();
        Arrays.sort(c);
        check(String.valueOf(c), "Kaehkrrstuu");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) sb.append(i);
        check(sb.reverse().toString(), "43210");
        check("abc".equals(new String("abc")), true);   // compare strings with equals, not ==
        check("apple".compareTo("banana") < 0, true);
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
