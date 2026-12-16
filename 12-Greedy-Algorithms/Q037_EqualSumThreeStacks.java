/*
 * Problem   : Find maximum sum possible equal sum of three stacks
 * Sheets    : Love Babbar 450 #253 (Greedy)
 *
 * QUESTION
 * Three stacks of positive numbers (top first). Remove some top elements so all three stacks have the same sum, as large as possible.
 *
 * APPROACH
 * Compute each stack's sum; repeatedly pop from the stack with the largest sum until all three sums are equal (or a stack is empty → 0).
 *
 * COMPLEXITY: Time O(n1 + n2 + n3), Space O(1)
 *
 * Run: java Q037_EqualSumThreeStacks.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q037_EqualSumThreeStacks {
    static int maxEqualSum(int[] s1, int[] s2, int[] s3) {
        int a = Arrays.stream(s1).sum(), b = Arrays.stream(s2).sum(), c = Arrays.stream(s3).sum();
        int i = 0, j = 0, k = 0;
        while (!(a == b && b == c)) {
            if (a >= b && a >= c) a -= s1[i++];
            else if (b >= a && b >= c) b -= s2[j++];
            else c -= s3[k++];
        }
        return a;
    }

    public static void main(String[] args) {
        check(maxEqualSum(new int[]{3, 2, 1, 1, 1}, new int[]{4, 3, 2}, new int[]{1, 1, 4, 1}), 5);
        check(maxEqualSum(new int[]{1}, new int[]{2}, new int[]{3}), 0);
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
