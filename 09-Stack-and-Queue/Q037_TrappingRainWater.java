/*
 * Problem   : Trapping Rainwater
 * Sheets    : Striver A2Z #215 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp]) · Love Babbar 450 #29 (Array)
 * Practice  : https://leetcode.com/problems/trapping-rain-water/
 *
 * QUESTION
 * Bars of width 1 have heights h[i]. How much rain water is trapped between them?
 *
 * APPROACH
 * Water above bar i = min(max height on its left, max on its right) - h[i]. Two pointers: move the side with the smaller maximum inwards, because that side's water level is already decided by its own maximum.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q037_TrappingRainWater.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q037_TrappingRainWater {
    static long trap(int[] h) {
        int l = 0, r = h.length - 1, leftMax = 0, rightMax = 0;
        long water = 0;
        while (l < r) {
            if (h[l] <= h[r]) {
                leftMax = Math.max(leftMax, h[l]);
                water += leftMax - h[l++];
            } else {
                rightMax = Math.max(rightMax, h[r]);
                water += rightMax - h[r--];
            }
        }
        return water;
    }

    public static void main(String[] args) {
        check(trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}), 6L);
        check(trap(new int[]{4, 2, 0, 3, 2, 5}), 9L);
        check(trap(new int[]{3, 0, 0, 2, 0, 4}), 10L);
        check(trap(new int[]{1}), 0L);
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
