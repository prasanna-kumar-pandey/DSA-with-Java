/*
 * Problem   : Merge two sorted arrays without extra space
 * Sheets    : Striver A2Z #72 (Step 3.3: Hard) · Love Babbar 450 #12 (Array) · Love Babbar 450 #103 (Searching & Sorting)
 * Practice  : https://leetcode.com/problems/merge-sorted-array/
 *
 * QUESTION
 * Two sorted arrays a (size n) and b (size m): rearrange them so that a holds the n smallest elements and b the rest, both sorted, without extra space. (LeetCode 88 is the variant where a has room for both.)
 *
 * APPROACH
 * Approach 1: compare a's largest with b's smallest from the boundary: while a[i] > b[j] swap them (i from n-1 down, j from 0 up), then sort both arrays — O((n+m) log(n+m)). Approach 2 (gap method, Shell-sort idea): gap = ceil((n+m)/2); compare elements gap apart across the combined index space and swap if out of order; halve the gap until it is 1. For LeetCode 88 fill from the back with three pointers.
 *
 * COMPLEXITY: Gap method: Time O((n+m) log(n+m)), Space O(1)
 *
 * Run: java Q051_MergeSortedNoExtraSpace.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q051_MergeSortedNoExtraSpace {
    static void swapIfGreater(int[] a, int[] b, int i, int j) { if (a[i] > b[j]) { int t = a[i]; a[i] = b[j]; b[j] = t; } }

    static void mergeBoundary(int[] a, int[] b) {
        int i = a.length - 1, j = 0;
        while (i >= 0 && j < b.length && a[i] > b[j]) {
            int t = a[i]; a[i] = b[j]; b[j] = t;
            i--;
            j++;
        }
        Arrays.sort(a);
        Arrays.sort(b);
    }

    static void mergeGap(int[] a, int[] b) {
        int n = a.length, m = b.length, len = n + m;
        int gap = len / 2 + len % 2;
        while (gap > 0) {
            int l = 0, r = gap;
            while (r < len) {
                if (l < n && r >= n) swapIfGreater(a, b, l, r - n);
                else if (l >= n) swapIfGreater(b, b, l - n, r - n);
                else swapIfGreater(a, a, l, r);
                l++;
                r++;
            }
            if (gap == 1) break;
            gap = gap / 2 + gap % 2;
        }
    }

    static void mergeLeetCode(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1, k = m + n - 1;
        while (j >= 0) nums1[k--] = (i >= 0 && nums1[i] > nums2[j]) ? nums1[i--] : nums2[j--];
    }

    public static void main(String[] args) {
        int[] a = {1, 4, 8, 10}, b = {2, 3, 9};
        mergeGap(a, b);
        check(a, new int[]{1, 2, 3, 4});
        check(b, new int[]{8, 9, 10});
        int[] c = {1, 3, 5, 7}, d = {0, 2, 6, 8, 9};
        mergeBoundary(c, d);
        check(c, new int[]{0, 1, 2, 3});
        check(d, new int[]{5, 6, 7, 8, 9});
        int[] n1 = {1, 2, 3, 0, 0, 0};
        mergeLeetCode(n1, 3, new int[]{2, 5, 6}, 3);
        check(n1, new int[]{1, 2, 2, 3, 5, 6});
        Random r = new Random(8);
        for (int t = 0; t < 300; t++) {
            int[] x = r.ints(r.nextInt(10) + 1, 0, 30).sorted().toArray(), y = r.ints(r.nextInt(10) + 1, 0, 30).sorted().toArray();
            int[] all = IntStream.concat(Arrays.stream(x), Arrays.stream(y)).sorted().toArray();
            mergeGap(x, y);
            int[] got = IntStream.concat(Arrays.stream(x), Arrays.stream(y)).toArray();
            if (!Arrays.equals(got, all)) throw new AssertionError();
        }
        System.out.println("  300 random pairs merged correctly   [OK]");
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
