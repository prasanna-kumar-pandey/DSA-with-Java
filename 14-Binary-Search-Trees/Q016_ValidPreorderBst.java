/*
 * Problem   : Check preorder is valid or not
 * Sheets    : Love Babbar 450 #215 (Binary Search Trees)
 *
 * QUESTION
 * Check whether an array can be the preorder traversal of a BST.
 *
 * APPROACH
 * Stack + lower bound: when a larger value arrives, pop all smaller values — the last popped becomes the lower bound (we are now in its right subtree). Any later value below the bound is invalid.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q016_ValidPreorderBst.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_ValidPreorderBst {
    static boolean canRepresentBST(int[] pre) {
        Deque<Integer> st = new ArrayDeque<>();
        int lower = Integer.MIN_VALUE;
        for (int x : pre) {
            if (x < lower) return false;
            while (!st.isEmpty() && st.peek() < x) lower = st.pop();
            st.push(x);
        }
        return true;
    }

    public static void main(String[] args) {
        check(canRepresentBST(new int[]{2, 4, 3}), true);
        check(canRepresentBST(new int[]{2, 4, 1}), false);
        check(canRepresentBST(new int[]{40, 30, 35, 80, 100}), true);
        check(canRepresentBST(new int[]{40, 30, 35, 20, 80, 100}), false);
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
