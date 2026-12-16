/*
 * Problem   : Palindrome Partitioning
 * Sheets    : Striver A2Z #171 (Step 7.3: Trying out all Combos / Hard) · Love Babbar 450 #260 (BackTracking)
 * Practice  : https://leetcode.com/problems/palindrome-partitioning/
 *
 * QUESTION
 * Partition a string so that every part is a palindrome; return all such partitions.
 *
 * APPROACH
 * From index start try every end; if s[start..end] is a palindrome, take it as the next part and recurse from end + 1.
 *
 * COMPLEXITY: Time O(2ⁿ · n), Space O(n)
 *
 * Run: java Q028_PalindromePartitioning.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_PalindromePartitioning {
    static boolean isPal(String s, int l, int r) { while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false; return true; }

    static void solve(String s, int start, List<String> cur, List<List<String>> out) {
        if (start == s.length()) { out.add(new ArrayList<>(cur)); return; }
        for (int end = start; end < s.length(); end++) {
            if (!isPal(s, start, end)) continue;
            cur.add(s.substring(start, end + 1));
            solve(s, end + 1, cur, out);
            cur.remove(cur.size() - 1);
        }
    }

    static List<List<String>> partition(String s) { List<List<String>> out = new ArrayList<>(); solve(s, 0, new ArrayList<>(), out); return out; }

    public static void main(String[] args) {
        check(partition("aab"), List.of(List.of("a", "a", "b"), List.of("aa", "b")));
        check(partition("a"), List.of(List.of("a")));
        check(partition("nitin").size(), 3);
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
