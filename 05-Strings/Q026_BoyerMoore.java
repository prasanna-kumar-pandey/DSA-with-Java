/*
 * Problem   : Boyer Moore Algorithm for Pattern Searching.
 * Sheets    : Love Babbar 450 #71 (String)
 *
 * QUESTION
 * Find all occurrences of a pattern in a text using the Boyer-Moore algorithm (bad character heuristic).
 *
 * APPROACH
 * Compare the pattern right to left. On a mismatch at pattern position j with text character c, shift the pattern so that the last occurrence of c in the pattern lines up with it: shift = max(1, j − last[c]). After a full match shift so the next text character aligns with its last occurrence in the pattern.
 *
 * COMPLEXITY: Best O(n/m), worst O(n·m); Space O(alphabet)
 *
 * Run: java Q026_BoyerMoore.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_BoyerMoore {
    static List<Integer> search(String txt, String pat) {
        int[] last = new int[256];
        Arrays.fill(last, -1);
        for (int i = 0; i < pat.length(); i++) last[pat.charAt(i)] = i;
        List<Integer> res = new ArrayList<>();
        int n = txt.length(), m = pat.length(), s = 0;
        while (s <= n - m) {
            int j = m - 1;
            while (j >= 0 && pat.charAt(j) == txt.charAt(s + j)) j--;
            if (j < 0) {
                res.add(s);
                s += s + m < n ? m - last[txt.charAt(s + m)] : 1;
            } else s += Math.max(1, j - last[txt.charAt(s + j)]);
        }
        return res;
    }

    public static void main(String[] args) {
        check(search("ABAAABCD", "ABC"), List.of(4));
        check(search("AABAACAADAABAABA", "AABA"), List.of(0, 9, 12));
        Random r = new Random(6);
        for (int t = 0; t < 200; t++) {
            StringBuilder a = new StringBuilder(), b = new StringBuilder();
            for (int i = r.nextInt(40); i > 0; i--) a.append((char) ('a' + r.nextInt(3)));
            for (int i = 1 + r.nextInt(3); i > 0; i--) b.append((char) ('a' + r.nextInt(3)));
            List<Integer> expect = new ArrayList<>();
            for (int i = a.indexOf(b.toString()); i >= 0; i = a.indexOf(b.toString(), i + 1)) expect.add(i);
            if (!search(a.toString(), b.toString()).equals(expect)) throw new AssertionError();
        }
        System.out.println("  200 random searches match String.indexOf   [OK]");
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
