/*
 * Problem   : Jump Game 2
 * Sheets    : Striver A2Z #265 (Step 12.2: Medium/Hard) · Love Babbar 450 #10 (Array) · Love Babbar 450 #407 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/jump-game-ii/
 *
 * QUESTION
 * Return the minimum number of jumps to reach the last index (-1 if impossible — the GFG version).
 *
 * APPROACH
 * BFS by levels on ranges: the current range [l, r] is reachable in `jumps` jumps; the next range ends at the farthest i + a[i] for i in [l, r].
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q015_JumpGameII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_JumpGameII {
    static int jump(int[] a) {
        int jumps = 0, l = 0, r = 0;
        while (r < a.length - 1) {
            int far = r;
            for (int i = l; i <= r; i++) far = Math.max(far, i + a[i]);
            if (far == r) return -1;
            l = r + 1;
            r = far;
            jumps++;
        }
        return jumps;
    }

    public static void main(String[] args) {
        check(jump(new int[]{2, 3, 1, 1, 4}), 2);
        check(jump(new int[]{1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9}), 3);
        check(jump(new int[]{1, 0, 3}), -1);
        check(jump(new int[]{0}), 0);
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
