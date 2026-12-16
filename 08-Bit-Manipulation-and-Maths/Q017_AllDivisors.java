/*
 * Problem   : All Divisors of a Number
 * Sheets    : Striver A2Z #193 (Step 8.3: Advanced Maths)
 *
 * QUESTION
 * Return all divisors of n in sorted order (n up to about 10⁹).
 *
 * APPROACH
 * Pair divisors (i, n / i) for i ≤ √n; collect small ones ascending and large ones descending, then join.
 *
 * COMPLEXITY: Time O(√n), Space O(number of divisors)
 *
 * Run: java Q017_AllDivisors.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_AllDivisors {
    static List<Integer> divisors(int n) {
        List<Integer> lo = new ArrayList<>(), hi = new ArrayList<>();
        for (int i = 1; (long) i * i <= n; i++) {
            if (n % i == 0) {
                lo.add(i);
                if (i != n / i) hi.add(n / i);
            }
        }
        Collections.reverse(hi);
        lo.addAll(hi);
        return lo;
    }

    public static void main(String[] args) {
        check(divisors(20), List.of(1, 2, 4, 5, 10, 20));
        check(divisors(21), List.of(1, 3, 7, 21));
        check(divisors(735134400).size(), 1344);                  // a highly composite number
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
