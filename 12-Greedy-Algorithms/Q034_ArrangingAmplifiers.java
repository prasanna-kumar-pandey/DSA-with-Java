/*
 * Problem   : ARRANGE -Arranging Amplifiers
 * Sheets    : Love Babbar 450 #248 (Greedy)
 *
 * QUESTION
 * (SPOJ ARRANGE) A signal starting at 1 passes through amplifiers in the chosen order; an amplifier with number A turns signal X into A^X, so the order a1 a2 … an produces an^(…^(a2^a1)). Numbers greater than 1 are distinct (1 may repeat). Print the order with the largest output (ties: larger numbers first).
 *
 * APPROACH
 * 1s contribute nothing as exponents at the top, so put all 1s first. For numbers ≥ 2 a larger exponent beats a larger base, so sort the rest in descending order. The only exception: exactly the two numbers 2 and 3 → "2 3" (3² = 9 > 2³ = 8).
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q034_ArrangingAmplifiers.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q034_ArrangingAmplifiers {
    static List<Integer> arrange(int[] a) {
        List<Integer> ones = new ArrayList<>(), rest = new ArrayList<>();
        for (int x : a) (x == 1 ? ones : rest).add(x);
        rest.sort(Comparator.reverseOrder());
        if (rest.size() == 2 && rest.get(0) == 3 && rest.get(1) == 2) Collections.reverse(rest);
        ones.addAll(rest);
        return ones;
    }

    static java.math.BigInteger value(List<Integer> order) {
        java.math.BigInteger v = java.math.BigInteger.ONE;
        boolean first = true;
        for (int x : order) {
            v = first ? java.math.BigInteger.valueOf(x) : java.math.BigInteger.valueOf(x).pow(v.intValueExact());
            first = false;
        }
        return v;
    }

    static void perms(List<Integer> cur, List<Integer> left, List<List<Integer>> out) {
        if (left.isEmpty()) { out.add(new ArrayList<>(cur)); return; }
        for (int i = 0; i < left.size(); i++) {
            List<Integer> l2 = new ArrayList<>(left);
            cur.add(l2.remove(i));
            perms(cur, l2, out);
            cur.remove(cur.size() - 1);
        }
    }

    public static void main(String[] args) {
        check(arrange(new int[]{1, 1, 1, 2}), List.of(1, 1, 1, 2));
        check(arrange(new int[]{2, 3}), List.of(2, 3));
        check(arrange(new int[]{3, 4, 1}), List.of(1, 4, 3));
        int[][] tests = {{2, 3, 4}, {1, 2, 3}, {1, 1, 2, 3}, {4, 2}, {3, 4}, {1, 3, 4}, {2, 4, 1}};
        for (int[] t : tests) {
            List<List<Integer>> all = new ArrayList<>();
            perms(new ArrayList<>(), Arrays.stream(t).boxed().collect(Collectors.toList()), all);
            java.math.BigInteger max = all.stream().map(Q034_ArrangingAmplifiers::value).max(Comparator.naturalOrder()).get();
            if (!value(arrange(t)).equals(max)) throw new AssertionError(Arrays.toString(t));
        }
        System.out.println("  greedy arrangement is optimal on all small test sets   [OK]");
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
