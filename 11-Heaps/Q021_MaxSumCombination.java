/*
 * Problem   : Maximum Sum Combination
 * Sheets    : Striver A2Z #255 (Step 11.3: Hard Problems)
 *
 * QUESTION
 * Given arrays A and B of size n, return the k largest sums A[i] + B[j] over all pairs (i, j).
 *
 * APPROACH
 * Sort both descending. The largest sum is A[0] + B[0]. Use a max-heap of (sum, i, j) with a visited set; after popping (i, j) push (i+1, j) and (i, j+1).
 *
 * COMPLEXITY: Time O(n log n + k log k), Space O(k)
 *
 * Run: java Q021_MaxSumCombination.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_MaxSumCombination {
    static List<Integer> maxCombinations(int[] a0, int[] b0, int k) {
        Integer[] a = Arrays.stream(a0).boxed().sorted(Collections.reverseOrder()).toArray(Integer[]::new);
        Integer[] b = Arrays.stream(b0).boxed().sorted(Collections.reverseOrder()).toArray(Integer[]::new);
        int n = a.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> y[0] - x[0]);
        Set<Long> seen = new HashSet<>();
        pq.offer(new int[]{a[0] + b[0], 0, 0});
        seen.add(0L);
        List<Integer> res = new ArrayList<>();
        while (res.size() < k) {
            int[] t = pq.poll();
            res.add(t[0]);
            int i = t[1], j = t[2];
            if (i + 1 < n && seen.add((long) (i + 1) * n + j)) pq.offer(new int[]{a[i + 1] + b[j], i + 1, j});
            if (j + 1 < n && seen.add((long) i * n + j + 1)) pq.offer(new int[]{a[i] + b[j + 1], i, j + 1});
        }
        return res;
    }

    public static void main(String[] args) {
        check(maxCombinations(new int[]{3, 2}, new int[]{1, 4}, 2), List.of(7, 6));
        check(maxCombinations(new int[]{1, 4, 2, 3}, new int[]{2, 5, 1, 6}, 4), List.of(10, 9, 9, 8));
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
