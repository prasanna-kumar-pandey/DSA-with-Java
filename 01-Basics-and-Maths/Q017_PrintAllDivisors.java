/*
 * Problem   : Print all Divisors
 * Sheets    : Striver A2Z #17 (Step 1.4: Know Basic Maths)
 * Practice  : https://takeuforward.org/data-structure/print-all-divisors-of-a-given-number/
 *
 * QUESTION
 * Return all divisors of n in increasing order.
 *
 * APPROACH
 * Divisors come in pairs (i, n / i) with i ≤ √n. Loop i from 1 while i·i ≤ n, add i and n / i (once if they are equal), then sort.
 *
 * COMPLEXITY: Time O(√n + d log d) where d is the number of divisors, Space O(d)
 *
 * Run: java Q017_PrintAllDivisors.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_PrintAllDivisors {
    static List<Integer> divisors(int n) {
        List<Integer> small = new ArrayList<>(), large = new ArrayList<>();
        for (int i = 1; (long) i * i <= n; i++) {
            if (n % i == 0) {
                small.add(i);
                if (i != n / i) large.add(n / i);
            }
        }
        Collections.reverse(large);          // large divisors were found in decreasing order
        small.addAll(large);
        return small;
    }

    public static void main(String[] args) {
        check(divisors(36), List.of(1, 2, 3, 4, 6, 9, 12, 18, 36));
        check(divisors(97), List.of(1, 97));
        check(divisors(1), List.of(1));
        check(divisors(1_000_000_007).size(), 2);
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
