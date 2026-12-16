/*
 * Problem   : Minimum Insertions/Deletions to Convert String | (DP- 30)
 * Sheets    : Striver A2Z #412 (Step 16.5: DP on Strings)
 * Practice  : https://leetcode.com/problems/delete-operation-for-two-strings/
 *
 * QUESTION
 * Minimum number of deletions and insertions to convert string a into b (LeetCode 583: minimum deletions from both to make them equal).
 *
 * APPROACH
 * Keep their LCS: delete n − LCS characters from a and insert m − LCS characters of b. Total n + m − 2·LCS.
 *
 * COMPLEXITY: Time O(n·m), Space O(m)
 *
 * Run: java Q059_MinInsertDeleteConvert.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q059_MinInsertDeleteConvert {
    static int minOperations(String a, String b) {
        int[] prev = new int[b.length() + 1];
        for (int i = 1; i <= a.length(); i++) {
            int[] cur = new int[b.length() + 1];
            for (int j = 1; j <= b.length(); j++) cur[j] = a.charAt(i - 1) == b.charAt(j - 1) ? prev[j - 1] + 1 : Math.max(prev[j], cur[j - 1]);
            prev = cur;
        }
        return a.length() + b.length() - 2 * prev[b.length()];
    }

    public static void main(String[] args) {
        check(minOperations("sea", "eat"), 2);
        check(minOperations("leetcode", "etco"), 4);
        check(minOperations("heap", "pea"), 3);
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
