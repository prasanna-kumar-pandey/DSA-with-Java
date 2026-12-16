/*
 * Problem   : Patterns
 * Sheets    : Striver A2Z #10 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #460 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #461 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #462 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #463 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #464 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #465 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #466 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #467 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #468 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #469 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #470 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #471 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #472 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #473 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #474 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #475 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #476 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #477 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #478 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #479 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #480 (Step 1.2: Build-up Logical Thinking) · Striver A2Z #481 (Step 1.2: Build-up Logical Thinking)
 * Practice  : https://takeuforward.org/strivers-a2z-dsa-course/must-do-pattern-problems-before-starting-dsa/
 *
 * QUESTION
 * Print the 22 classic star and number patterns for a given n (square, right triangles, pyramids, diamonds, number and letter triangles, hollow square, symmetric butterfly, concentric number square).
 *
 * APPROACH
 * Each pattern is a function returning the lines as a string so it can be printed and tested. For row i (0-based) derive the count of spaces and symbols, e.g. pyramid row i has n-i-1 spaces and 2i+1 stars.
 *
 * COMPLEXITY: O(n²) for each pattern
 *
 * Run: java Q010_Patterns.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_Patterns {
    static String rows(List<String> l) { return String.join("\n", l); }

    static String p1Square(int n) { List<String> r = new ArrayList<>(); for (int i = 0; i < n; i++) r.add("*".repeat(n)); return rows(r); }
    static String p2RightTriangle(int n) { List<String> r = new ArrayList<>(); for (int i = 1; i <= n; i++) r.add("*".repeat(i)); return rows(r); }
    static String p3NumberTriangle(int n) { List<String> r = new ArrayList<>(); for (int i = 1; i <= n; i++) { StringBuilder sb = new StringBuilder(); for (int j = 1; j <= i; j++) sb.append(j); r.add(sb.toString()); } return rows(r); }
    static String p4RepeatedNumber(int n) { List<String> r = new ArrayList<>(); for (int i = 1; i <= n; i++) r.add(String.valueOf(i).repeat(i)); return rows(r); }
    static String p5InvertedTriangle(int n) { List<String> r = new ArrayList<>(); for (int i = n; i >= 1; i--) r.add("*".repeat(i)); return rows(r); }
    static String p6InvertedNumbers(int n) { List<String> r = new ArrayList<>(); for (int i = n; i >= 1; i--) { StringBuilder sb = new StringBuilder(); for (int j = 1; j <= i; j++) sb.append(j); r.add(sb.toString()); } return rows(r); }
    static String p7Pyramid(int n) { List<String> r = new ArrayList<>(); for (int i = 0; i < n; i++) r.add(" ".repeat(n - i - 1) + "*".repeat(2 * i + 1)); return rows(r); }
    static String p8InvertedPyramid(int n) { List<String> r = new ArrayList<>(); for (int i = n - 1; i >= 0; i--) r.add(" ".repeat(n - i - 1) + "*".repeat(2 * i + 1)); return rows(r); }
    static String p9Diamond(int n) { return p7Pyramid(n) + "\n" + p8InvertedPyramid(n); }
    static String p10HalfDiamond(int n) { List<String> r = new ArrayList<>(); for (int i = 1; i <= 2 * n - 1; i++) r.add("*".repeat(i <= n ? i : 2 * n - i)); return rows(r); }
    static String p11BinaryTriangle(int n) { List<String> r = new ArrayList<>(); for (int i = 0; i < n; i++) { StringBuilder sb = new StringBuilder(); int start = i % 2 == 0 ? 1 : 0; for (int j = 0; j <= i; j++) { sb.append(start); start = 1 - start; } r.add(sb.toString()); } return rows(r); }
    static String p12NumberCrown(int n) { List<String> r = new ArrayList<>(); for (int i = 1; i <= n; i++) { StringBuilder sb = new StringBuilder(); for (int j = 1; j <= i; j++) sb.append(j); sb.append(" ".repeat(2 * (n - i))); for (int j = i; j >= 1; j--) sb.append(j); r.add(sb.toString()); } return rows(r); }
    static String p13Floyd(int n) { List<String> r = new ArrayList<>(); int k = 1; for (int i = 1; i <= n; i++) { StringJoiner sj = new StringJoiner(" "); for (int j = 1; j <= i; j++) sj.add(String.valueOf(k++)); r.add(sj.toString()); } return rows(r); }
    static String p14LetterTriangle(int n) { List<String> r = new ArrayList<>(); for (int i = 0; i < n; i++) { StringBuilder sb = new StringBuilder(); for (char c = 'A'; c <= 'A' + i; c++) sb.append(c); r.add(sb.toString()); } return rows(r); }
    static String p15ReverseLetterTriangle(int n) { List<String> r = new ArrayList<>(); for (int i = n; i >= 1; i--) { StringBuilder sb = new StringBuilder(); for (char c = 'A'; c < 'A' + i; c++) sb.append(c); r.add(sb.toString()); } return rows(r); }
    static String p16AlphaRamp(int n) { List<String> r = new ArrayList<>(); for (int i = 0; i < n; i++) r.add(String.valueOf((char) ('A' + i)).repeat(i + 1)); return rows(r); }
    static String p17AlphaHill(int n) { List<String> r = new ArrayList<>(); for (int i = 0; i < n; i++) { StringBuilder sb = new StringBuilder(" ".repeat(n - i - 1)); for (int j = 0; j <= i; j++) sb.append((char) ('A' + j)); for (int j = i - 1; j >= 0; j--) sb.append((char) ('A' + j)); r.add(sb.toString()); } return rows(r); }
    static String p18AlphaTriangleFromEnd(int n) { List<String> r = new ArrayList<>(); for (int i = 0; i < n; i++) { StringJoiner sj = new StringJoiner(" "); for (char c = (char) ('A' + n - 1 - i); c <= 'A' + n - 1; c++) sj.add(String.valueOf(c)); r.add(sj.toString()); } return rows(r); }
    static String p19SymmetricVoid(int n) { List<String> r = new ArrayList<>(); for (int i = 0; i < n; i++) r.add("*".repeat(n - i) + " ".repeat(2 * i) + "*".repeat(n - i)); for (int i = n - 1; i >= 0; i--) r.add("*".repeat(n - i) + " ".repeat(2 * i) + "*".repeat(n - i)); return rows(r); }
    static String p20Butterfly(int n) { List<String> r = new ArrayList<>(); for (int i = 1; i <= 2 * n - 1; i++) { int s = i <= n ? i : 2 * n - i; r.add("*".repeat(s) + " ".repeat(2 * (n - s)) + "*".repeat(s)); } return rows(r); }
    static String p21HollowSquare(int n) { List<String> r = new ArrayList<>(); for (int i = 0; i < n; i++) r.add(i == 0 || i == n - 1 ? "*".repeat(n) : "*" + " ".repeat(n - 2) + "*"); return rows(r); }
    static String p22NumberSquare(int n) { List<String> r = new ArrayList<>(); int size = 2 * n - 1; for (int i = 0; i < size; i++) { StringBuilder sb = new StringBuilder(); for (int j = 0; j < size; j++) { int d = Math.min(Math.min(i, j), Math.min(size - 1 - i, size - 1 - j)); sb.append(n - d); } r.add(sb.toString()); } return rows(r); }

    public static void main(String[] args) {
        System.out.println("Pattern 7 (pyramid):\n" + p7Pyramid(4));
        System.out.println("Pattern 20 (butterfly):\n" + p20Butterfly(3));
        System.out.println("Pattern 22 (number square):\n" + p22NumberSquare(3));
        check(p1Square(2), "**\n**");
        check(p2RightTriangle(3), "*\n**\n***");
        check(p3NumberTriangle(3), "1\n12\n123");
        check(p4RepeatedNumber(3), "1\n22\n333");
        check(p5InvertedTriangle(3), "***\n**\n*");
        check(p6InvertedNumbers(3), "123\n12\n1");
        check(p7Pyramid(3), "  *\n ***\n*****");
        check(p8InvertedPyramid(3), "*****\n ***\n  *");
        check(p9Diamond(2), " *\n***\n***\n *");
        check(p10HalfDiamond(3), "*\n**\n***\n**\n*");
        check(p11BinaryTriangle(4), "1\n01\n101\n0101");
        check(p12NumberCrown(3), "1    1\n12  21\n123321");
        check(p13Floyd(3), "1\n2 3\n4 5 6");
        check(p14LetterTriangle(3), "A\nAB\nABC");
        check(p15ReverseLetterTriangle(3), "ABC\nAB\nA");
        check(p16AlphaRamp(3), "A\nBB\nCCC");
        check(p17AlphaHill(3), "  A\n ABA\nABCBA");
        check(p18AlphaTriangleFromEnd(3), "C\nB C\nA B C");
        check(p19SymmetricVoid(2), "****\n*  *\n*  *\n****");
        check(p20Butterfly(2), "*  *\n****\n*  *");
        check(p21HollowSquare(4), "****\n*  *\n*  *\n****");
        check(p22NumberSquare(2), "222\n212\n222");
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
