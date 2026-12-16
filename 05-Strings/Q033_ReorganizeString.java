/*
 * Problem   : Rearrange characters in a string such that no two adjacent are same
 * Sheets    : Love Babbar 450 #80 (String) · Love Babbar 450 #252 (Greedy) · Love Babbar 450 #319 (Heap) · Love Babbar 450 #327 (Heap)
 *
 * QUESTION
 * Rearrange the characters of a string so that no two adjacent characters are equal; return "" if impossible.
 *
 * APPROACH
 * Greedy with a max-heap by frequency: each step take the most frequent character that differs from the previous one. Hold back the character just used for one step. Impossible exactly when some count > (n + 1) / 2.
 *
 * COMPLEXITY: Time O(n log 26), Space O(26)
 *
 * Run: java Q033_ReorganizeString.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q033_ReorganizeString {
    static String reorganize(String s) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) cnt[c - 'a']++;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] != b[1] ? b[1] - a[1] : a[0] - b[0]);
        for (int i = 0; i < 26; i++) if (cnt[i] > 0) pq.offer(new int[]{i, cnt[i]});
        StringBuilder sb = new StringBuilder();
        int[] held = null;
        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            sb.append((char) ('a' + top[0]));
            top[1]--;
            if (held != null && held[1] > 0) pq.offer(held);
            held = top;
        }
        return sb.length() == s.length() ? sb.toString() : "";
    }

    static boolean valid(String orig, String r) {
        if (r.length() != orig.length()) return false;
        for (int i = 1; i < r.length(); i++) if (r.charAt(i) == r.charAt(i - 1)) return false;
        char[] a = orig.toCharArray(), b = r.toCharArray();
        Arrays.sort(a); Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    public static void main(String[] args) {
        check(reorganize("aab"), "aba");
        check(reorganize("aaab"), "");
        check(valid("geeksforgeeks", reorganize("geeksforgeeks")), true);
        Random r = new Random(10);
        for (int t = 0; t < 300; t++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 1 + r.nextInt(12); i > 0; i--) sb.append((char) ('a' + r.nextInt(3)));
            String s = sb.toString(), res = reorganize(s);
            int max = 0;
            for (char c = 'a'; c <= 'c'; c++) { final char cc = c; max = Math.max(max, (int) s.chars().filter(x -> x == cc).count()); }
            boolean possible = max <= (s.length() + 1) / 2;
            if (possible ? !valid(s, res) : !res.isEmpty()) throw new AssertionError(s);
        }
        System.out.println("  300 random strings: valid answer exactly when possible   [OK]");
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
