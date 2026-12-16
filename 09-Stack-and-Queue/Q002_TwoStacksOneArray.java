/*
 * Problem   : Implement 2 stack in an array
 * Sheets    : Love Babbar 450 #275 (Stacks & Queues)
 *
 * QUESTION
 * Implement two stacks in one array, using the space efficiently (no stack overflows while the array has free space).
 *
 * APPROACH
 * Stack 1 grows from the left end, stack 2 from the right end; they overflow only when the two tops meet.
 *
 * COMPLEXITY: O(1) per operation, O(n) space
 *
 * Run: java Q002_TwoStacksOneArray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_TwoStacksOneArray {
    static class TwoStacks {
        final int[] arr;
        int top1 = -1, top2;
        TwoStacks(int n) { arr = new int[n]; top2 = n; }
        boolean push1(int x) { if (top1 + 1 == top2) return false; arr[++top1] = x; return true; }
        boolean push2(int x) { if (top1 + 1 == top2) return false; arr[--top2] = x; return true; }
        int pop1() { return top1 < 0 ? -1 : arr[top1--]; }
        int pop2() { return top2 == arr.length ? -1 : arr[top2++]; }
    }

    public static void main(String[] args) {
        TwoStacks s = new TwoStacks(4);
        s.push1(2); s.push1(3); s.push2(4);
        check(s.pop1(), 3);
        check(s.pop2(), 4);
        check(s.pop2(), -1);
        check(s.push2(9) && s.push2(8) && s.push2(7), true);
        check(s.push1(1), false);                          // array full (2, 7, 8, 9)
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
