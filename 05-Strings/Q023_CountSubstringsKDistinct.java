/*
 * Problem   : Count Number of Substrings
 * Sheets    : Striver A2Z #119 (Step 5.2: Medium String Problems)
 *
 * QUESTION
 * Count the substrings of s (lower-case letters) that contain exactly k distinct characters.
 *
 * APPROACH
 * exactly(k) = atMost(k) - atMost(k - 1). atMost(k) uses a sliding window: extend right, shrink left while there are more than k distinct letters; every window [l, r] adds r - l + 1 substrings ending at r.
 *
 * COMPLEXITY: Time O(n), Space O(1) (26 counters)
 *
 * Run: java Q023_CountSubstringsKDistinct.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_CountSubstringsKDistinct {
    static long atMost(String s, int k) {
        if (k < 0) return 0;
        int[] cnt = new int[26];
        int l = 0, distinct = 0;
        long res = 0;
        for (int r = 0; r < s.length(); r++) {
            if (cnt[s.charAt(r) - 'a']++ == 0) distinct++;
            while (distinct > k) if (--cnt[s.charAt(l++) - 'a'] == 0) distinct--;
            res += r - l + 1;
        }
        return res;
    }

    static long exactlyK(String s, int k) { return atMost(s, k) - atMost(s, k - 1); }

    static long brute(String s, int k) {
        long c = 0;
        for (int i = 0; i < s.length(); i++) { Set<Character> set = new HashSet<>(); for (int j = i; j < s.length(); j++) { set.add(s.charAt(j)); if (set.size() == k) c++; } }
        return c;
    }

    public static void main(String[] args) {
        check(exactlyK("aba", 2), 3L);
        check(exactlyK("abaaca", 1), 7L);
        check(exactlyK("cdad", 4), 0L);
        Random r = new Random(1);
        for (int t = 0; t < 300; t++) {
            StringBuilder sb = new StringBuilder();
            for (int i = r.nextInt(15); i > 0; i--) sb.append((char) ('a' + r.nextInt(4)));
            int k = r.nextInt(4) + 1;
            if (exactlyK(sb.toString(), k) != brute(sb.toString(), k)) throw new AssertionError();
        }
        System.out.println("  300 random strings match the brute force   [OK]");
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
