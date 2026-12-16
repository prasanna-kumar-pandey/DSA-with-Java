/*
 * Problem   : Find factorial of a large number
 * Sheets    : Love Babbar 450 #22 (Array)
 *
 * QUESTION
 * Compute n! for n up to ~1000 (far beyond long), as a list of digits.
 *
 * APPROACH
 * Store the number as a digit array (least significant first). Multiply by 2, 3, …, n with school multiplication, propagating carries.
 *
 * COMPLEXITY: Time O(n · digits), Space O(digits)
 *
 * Run: java Q012_FactorialLargeNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_FactorialLargeNumber {
    static String factorial(int n) {
        List<Integer> d = new ArrayList<>(List.of(1));
        for (int x = 2; x <= n; x++) {
            int carry = 0;
            for (int i = 0; i < d.size(); i++) {
                int p = d.get(i) * x + carry;
                d.set(i, p % 10);
                carry = p / 10;
            }
            while (carry > 0) { d.add(carry % 10); carry /= 10; }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = d.size() - 1; i >= 0; i--) sb.append(d.get(i));
        return sb.toString();
    }

    public static void main(String[] args) {
        check(factorial(5), "120");
        check(factorial(10), "3628800");
        java.math.BigInteger f = java.math.BigInteger.ONE;
        for (int i = 2; i <= 100; i++) f = f.multiply(java.math.BigInteger.valueOf(i));
        check(factorial(100), f.toString());
        System.out.println("  100! has " + factorial(100).length() + " digits");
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
