/*
 * Problem   : Find minimum swaps required to convert a Binary tree into BST
 * Sheets    : Love Babbar 450 #182 (Binary Trees)
 *
 * QUESTION
 * A complete binary tree is given as an array (children of i at 2i+1, 2i+2). Find the minimum swaps of node values to turn it into a BST.
 *
 * APPROACH
 * A BST's inorder is sorted. Take the inorder sequence of the array tree; the answer is the minimum swaps to sort that sequence (count cycles of the permutation; each cycle of length L costs L − 1).
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q010_MinSwapsTreeToBst.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_MinSwapsTreeToBst {
    static void inorder(int[] a, int i, List<Integer> out) {
        if (i >= a.length) return;
        inorder(a, 2 * i + 1, out);
        out.add(a[i]);
        inorder(a, 2 * i + 2, out);
    }

    static int minSwaps(int[] a) {
        List<Integer> in = new ArrayList<>();
        inorder(a, 0, in);
        int n = in.size();
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, Comparator.comparingInt(in::get));
        boolean[] vis = new boolean[n];
        int swaps = 0;
        for (int i = 0; i < n; i++) {
            int len = 0;
            for (int j = i; !vis[j]; j = idx[j]) { vis[j] = true; len++; }
            if (len > 0) swaps += len - 1;
        }
        return swaps;
    }

    public static void main(String[] args) {
        check(minSwaps(new int[]{5, 6, 7, 8, 9, 10, 11}), 3);
        check(minSwaps(new int[]{1, 2, 3}), 1);
        check(minSwaps(new int[]{2, 1, 3}), 0);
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
