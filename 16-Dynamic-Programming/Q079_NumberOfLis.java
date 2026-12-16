/*
 * Problem   : Number of Longest Increasing Subsequences|(DP-47)
 * Sheets    : Striver A2Z #429 (Step 16.7: DP on LIS)
 * Practice  : https://leetcode.com/problems/number-of-longest-increasing-subsequence/
 *
 * QUESTION
 * Count the longest strictly increasing subsequences.
 *
 * APPROACH
 * Alongside lis[i] keep cnt[i] = number of LIS ending at i: a longer extension resets cnt[i] = cnt[j]; an equal one adds cnt[j]. Sum cnt over indexes with the maximum length.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q079_NumberOfLis.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q079_NumberOfLis {
    static int findNumberOfLIS(int[] a) {
        int n = a.length, best = 0, total = 0;
        int[] len = new int[n], cnt = new int[n];
        for (int i = 0; i < n; i++) {
            len[i] = cnt[i] = 1;
            for (int j = 0; j < i; j++) if (a[j] < a[i]) {
                if (len[j] + 1 > len[i]) { len[i] = len[j] + 1; cnt[i] = cnt[j]; }
                else if (len[j] + 1 == len[i]) cnt[i] += cnt[j];
            }
            if (len[i] > best) { best = len[i]; total = cnt[i]; } else if (len[i] == best) total += cnt[i];
        }
        return total;
    }

    public static void main(String[] args) {
        check(findNumberOfLIS(new int[]{1, 3, 5, 4, 7}), 2);
        check(findNumberOfLIS(new int[]{2, 2, 2, 2, 2}), 5);
        check(findNumberOfLIS(new int[]{1, 2, 4, 3, 5, 4, 7, 2}), 3);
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
