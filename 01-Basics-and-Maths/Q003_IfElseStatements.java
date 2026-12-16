/*
 * Problem   : If Else statements
 * Sheets    : Striver A2Z #3 (Step 1.1: Things to Know in C++/Java/Python or any language)
 *
 * QUESTION
 * Use if / else if / else to classify a student's marks into grades and to check a leap year.
 *
 * APPROACH
 * Check conditions from the most specific to the least; the first true branch runs. A leap year is divisible by 400, or divisible by 4 but not by 100.
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q003_IfElseStatements.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_IfElseStatements {
    static String grade(int marks) {
        if (marks < 0 || marks > 100) return "invalid";
        else if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }

    static boolean isLeap(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        check(grade(95), "A");
        check(grade(75), "B");
        check(grade(39), "F");
        check(grade(101), "invalid");
        check(isLeap(2024), true);
        check(isLeap(1900), false);
        check(isLeap(2000), true);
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
