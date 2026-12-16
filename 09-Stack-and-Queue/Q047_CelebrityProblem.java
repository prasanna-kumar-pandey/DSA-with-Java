/*
 * Problem   : The Celebrity Problem
 * Sheets    : Striver A2Z #225 (Step 9.4: Implementation Problems) · Love Babbar 450 #282 (Stacks & Queues)
 * Practice  : https://leetcode.com/accounts/login/?next=/problems/find-the-celebrity/
 *
 * QUESTION
 * In a party of n people, M[i][j] = 1 means i knows j. A celebrity knows nobody and is known by everyone. Return the celebrity's index or -1.
 *
 * APPROACH
 * Two pointers: if top knows bottom, top cannot be the celebrity (top++); otherwise bottom cannot be (bottom--). The survivor is the only candidate — verify its row is all 0 and its column all 1 (except itself).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q047_CelebrityProblem.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q047_CelebrityProblem {
    static int celebrity(int[][] m) {
        int top = 0, bottom = m.length - 1;
        while (top < bottom) {
            if (m[top][bottom] == 1) top++; else bottom--;
        }
        int c = top;
        for (int i = 0; i < m.length; i++) {
            if (i == c) continue;
            if (m[c][i] == 1 || m[i][c] == 0) return -1;
        }
        return c;
    }

    public static void main(String[] args) {
        check(celebrity(new int[][]{{0, 1, 0}, {0, 0, 0}, {0, 1, 0}}), 1);
        check(celebrity(new int[][]{{0, 1}, {1, 0}}), -1);
        check(celebrity(new int[][]{{0, 1, 1, 0}, {0, 0, 0, 0}, {1, 1, 0, 0}, {0, 1, 1, 0}}), 1);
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
