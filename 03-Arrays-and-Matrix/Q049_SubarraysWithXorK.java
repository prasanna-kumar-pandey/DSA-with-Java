/*
 * Problem   : Count number of subarrays with given xor K
 * Sheets    : Striver A2Z #70 (Step 3.3: Hard)
 * Practice  : https://takeuforward.org/data-structure/count-the-number-of-subarrays-with-given-xor-k/
 *
 * QUESTION
 * Count the subarrays whose XOR equals k.
 *
 * APPROACH
 * Prefix XOR: subarray (i, j] has XOR k when px[j] ^ px[i] = k, i.e. px[i] = px[j] ^ k. Count earlier prefixes with a HashMap (start with {0: 1}).
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q049_SubarraysWithXorK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q049_SubarraysWithXorK {
    static int count(int[] a, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int xr = 0, res = 0;
        for (int x : a) {
            xr ^= x;
            res += freq.getOrDefault(xr ^ k, 0);
            freq.merge(xr, 1, Integer::sum);
        }
        return res;
    }

    static int brute(int[] a, int k) {
        int c = 0;
        for (int i = 0; i < a.length; i++) { int x = 0; for (int j = i; j < a.length; j++) { x ^= a[j]; if (x == k) c++; } }
        return c;
    }

    public static void main(String[] args) {
        check(count(new int[]{4, 2, 2, 6, 4}, 6), 4);
        check(count(new int[]{5, 6, 7, 8, 9}, 5), 2);
        Random r = new Random(7);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(20), 0, 8).toArray();
            int k = r.nextInt(8);
            if (count(a, k) != brute(a, k)) throw new AssertionError();
        }
        System.out.println("  300 random tests match the brute force   [OK]");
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
