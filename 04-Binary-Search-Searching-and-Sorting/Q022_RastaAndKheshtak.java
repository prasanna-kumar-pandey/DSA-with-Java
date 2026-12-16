/*
 * Problem   : Rasta and Kheshtak
 * Sheets    : Love Babbar 450 #109 (Searching & Sorting)
 *
 * QUESTION
 * (HackerEarth) Given two matrices, find the side of the largest square sub-matrix that appears in both.
 *
 * APPROACH
 * If a square of side s is common, so is one of side s − 1 → binary search on s. For a fixed s compute a 2-D rolling hash of every s×s square of the first matrix into a set, and check the squares of the second. (Hash rows with one base, then columns with another.)
 *
 * COMPLEXITY: Time O((N·M + P·Q) · log min) expected, Space O(N·M)
 *
 * Run: java Q022_RastaAndKheshtak.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_RastaAndKheshtak {
    static final long B1 = 131, B2 = 137;

    static Set<Long> hashes(int[][] a, int s) {
        int n = a.length, m = a[0].length;
        Set<Long> set = new HashSet<>();
        if (s > n || s > m) return set;
        long p1 = 1, p2 = 1;
        for (int i = 0; i < s; i++) { p1 *= B1; p2 *= B2; }
        long[][] row = new long[n][m - s + 1];
        for (int i = 0; i < n; i++) {
            long h = 0;
            for (int j = 0; j < m; j++) {
                h = h * B1 + a[i][j];
                if (j >= s) h -= a[i][j - s] * p1;
                if (j >= s - 1) row[i][j - s + 1] = h;
            }
        }
        for (int j = 0; j <= m - s; j++) {
            long h = 0;
            for (int i = 0; i < n; i++) {
                h = h * B2 + row[i][j];
                if (i >= s) h -= row[i - s][j] * p2;
                if (i >= s - 1) set.add(h);
            }
        }
        return set;
    }

    static int largestCommonSquare(int[][] a, int[][] b) {
        int lo = 0, hi = Math.min(Math.min(a.length, a[0].length), Math.min(b.length, b[0].length));
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            Set<Long> ha = hashes(a, mid);
            boolean common = hashes(b, mid).stream().anyMatch(ha::contains);
            if (common) lo = mid; else hi = mid - 1;
        }
        return lo;
    }

    static int brute(int[][] a, int[][] b) {
        int best = 0;
        for (int s = 1; s <= Math.min(a.length, b.length) && s <= Math.min(a[0].length, b[0].length); s++)
            for (int i = 0; i + s <= a.length; i++) for (int j = 0; j + s <= a[0].length; j++)
                for (int x = 0; x + s <= b.length; x++) for (int y = 0; y + s <= b[0].length; y++) {
                    boolean eq = true;
                    for (int r = 0; r < s && eq; r++) for (int c = 0; c < s; c++) if (a[i + r][j + c] != b[x + r][y + c]) { eq = false; break; }
                    if (eq) best = s;
                }
        return best;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 2, 0}, {1, 2, 1}, {1, 2, 3}};
        int[][] b = {{0, 1, 2}, {1, 1, 2}, {3, 1, 2}};
        check(largestCommonSquare(a, b), 2);
        Random r = new Random(11);
        for (int t = 0; t < 100; t++) {
            int[][] x = new int[2 + r.nextInt(4)][2 + r.nextInt(4)], y = new int[2 + r.nextInt(4)][2 + r.nextInt(4)];
            for (int[] row : x) for (int j = 0; j < row.length; j++) row[j] = r.nextInt(2);
            for (int[] row : y) for (int j = 0; j < row.length; j++) row[j] = r.nextInt(2);
            if (largestCommonSquare(x, y) != brute(x, y)) throw new AssertionError();
        }
        System.out.println("  100 random matrix pairs match the brute force   [OK]");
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
