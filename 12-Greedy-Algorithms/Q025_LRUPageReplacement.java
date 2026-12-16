/*
 * Problem   : Program for Least Recently Used (LRU) Page Replacement Algorithm
 * Sheets    : Striver A2Z #270 (Step 12.2: Medium/Hard) · Love Babbar 450 #240 (Greedy)
 *
 * QUESTION
 * Simulate LRU page replacement: with c frames and a reference string of pages, count the page faults.
 *
 * APPROACH
 * A LinkedHashSet keeps the pages in order of last use: on a hit move the page to the end; on a miss, if full remove the first (least recently used) page, then add the new one.
 *
 * COMPLEXITY: Time O(n), Space O(c)
 *
 * Run: java Q025_LRUPageReplacement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_LRUPageReplacement {
    static int pageFaults(int[] pages, int c) {
        LinkedHashSet<Integer> frames = new LinkedHashSet<>();
        int faults = 0;
        for (int p : pages) {
            if (frames.remove(p)) { frames.add(p); continue; }
            faults++;
            if (frames.size() == c) frames.remove(frames.iterator().next());
            frames.add(p);
        }
        return faults;
    }

    public static void main(String[] args) {
        check(pageFaults(new int[]{5, 0, 1, 3, 2, 4, 1, 0, 5}, 4), 8);
        check(pageFaults(new int[]{7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2}, 4), 6);
        check(pageFaults(new int[]{1, 2, 1, 2}, 2), 2);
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
