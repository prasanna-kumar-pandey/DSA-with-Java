/*
 * Problem   : Stack Permutations (Check if an array is stack permutation of other)
 * Sheets    : Love Babbar 450 #294 (Stacks & Queues)
 *
 * QUESTION
 * Can the output sequence be produced from the input sequence using one stack (push from input, pop to output)?
 *
 * APPROACH
 * Simulate: push input elements one by one; after each push pop while the stack top equals the next required output element. It is a stack permutation iff the stack ends empty.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q020_StackPermutation.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_StackPermutation {
    static boolean isStackPermutation(int[] in, int[] out) {
        Deque<Integer> st = new ArrayDeque<>();
        int j = 0;
        for (int x : in) {
            st.push(x);
            while (!st.isEmpty() && st.peek() == out[j]) { st.pop(); j++; }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        check(isStackPermutation(new int[]{1, 2, 3}, new int[]{2, 1, 3}), true);
        check(isStackPermutation(new int[]{1, 2, 3}, new int[]{3, 1, 2}), false);
        check(isStackPermutation(new int[]{1, 2, 3}, new int[]{3, 2, 1}), true);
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
