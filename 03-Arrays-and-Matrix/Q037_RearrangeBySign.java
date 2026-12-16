/*
 * Problem   : Rearrange the array in alternating positive and negative items
 * Sheets    : Striver A2Z #58 (Step 3.2: Medium) · Love Babbar 450 #20 (Array)
 * Practice  : https://leetcode.com/problems/rearrange-array-elements-by-sign/
 *
 * QUESTION
 * (a) The array has equally many positive and negative numbers: rearrange it so signs alternate starting with a positive, keeping the relative order of each sign. (b) Counts may differ: alternate as long as possible and append the rest in order. (c) Love Babbar's variant asks for O(1) extra space.
 *
 * APPROACH
 * (a) One pass writing positives to even indexes and negatives to odd indexes of a new array. (b) Split into two lists, alternate, then append the leftover. (c) O(1) space while keeping order: find the first element in a wrong position, then find the next element of the opposite sign after it and right-rotate that segment by one (O(n²) time).
 *
 * COMPLEXITY: (a)(b) O(n) time and space; (c) O(n²) time, O(1) space
 *
 * Run: java Q037_RearrangeBySign.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q037_RearrangeBySign {
    static int[] equalCounts(int[] a) {
        int[] res = new int[a.length];
        int pos = 0, neg = 1;
        for (int x : a) {
            if (x > 0) { res[pos] = x; pos += 2; }
            else { res[neg] = x; neg += 2; }
        }
        return res;
    }

    static int[] unequalCounts(int[] a) {
        List<Integer> p = new ArrayList<>(), n = new ArrayList<>();
        for (int x : a) (x >= 0 ? p : n).add(x);
        int[] res = new int[a.length];
        int k = 0, i = 0;
        for (; i < Math.min(p.size(), n.size()); i++) { res[k++] = p.get(i); res[k++] = n.get(i); }
        for (int j = i; j < p.size(); j++) res[k++] = p.get(j);
        for (int j = i; j < n.size(); j++) res[k++] = n.get(j);
        return res;
    }

    static void inPlace(int[] a) {                      // O(1) extra space, order kept
        int wrong = -1;
        for (int i = 0; i < a.length; i++) {
            if (wrong >= 0) {
                if ((a[i] >= 0) != (a[wrong] >= 0)) {    // opposite sign found: rotate a[wrong..i] right by one
                    int t = a[i];
                    for (int j = i; j > wrong; j--) a[j] = a[j - 1];
                    a[wrong] = t;
                    wrong = (i - wrong >= 2) ? wrong + 2 : -1;
                }
            } else if ((a[i] >= 0 && i % 2 == 1) || (a[i] < 0 && i % 2 == 0)) wrong = i;
        }
    }

    public static void main(String[] args) {
        check(equalCounts(new int[]{3, 1, -2, -5, 2, -4}), new int[]{3, -2, 1, -5, 2, -4});
        check(unequalCounts(new int[]{1, 2, -4, -5, 3, 4}), new int[]{1, -4, 2, -5, 3, 4});
        int[] a = {-5, -2, 5, 2, 4, 7, 1, 8, 0, -8};
        inPlace(a);
        check(a, new int[]{5, -5, 2, -2, 4, -8, 7, 1, 8, 0});
        int[] b = {1, 2, -4, -5, 3, 4};
        inPlace(b);
        check(b, unequalCounts(new int[]{1, 2, -4, -5, 3, 4}));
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
