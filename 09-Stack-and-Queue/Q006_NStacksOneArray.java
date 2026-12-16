/*
 * Problem   : Implement "N" stacks in an Array
 * Sheets    : Love Babbar 450 #277 (Stacks & Queues)
 *
 * QUESTION
 * Implement k stacks in a single array of size n so that any stack can use any free slot.
 *
 * APPROACH
 * Keep top[k] (index of each stack's top), next[n] (for a used slot: the slot below it; for a free slot: the next free slot) and a `free` head. Push takes a free slot and links it on top; pop returns the slot to the free list.
 *
 * COMPLEXITY: O(1) per operation, O(n + k) space
 *
 * Run: java Q006_NStacksOneArray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_NStacksOneArray {
    static class KStacks {
        final int[] arr, top, next;
        int free = 0;
        KStacks(int k, int n) {
            arr = new int[n]; top = new int[k]; next = new int[n];
            Arrays.fill(top, -1);
            for (int i = 0; i < n; i++) next[i] = i + 1 < n ? i + 1 : -1;
        }
        boolean push(int x, int sn) {
            if (free == -1) return false;
            int i = free;
            free = next[i];
            next[i] = top[sn];
            top[sn] = i;
            arr[i] = x;
            return true;
        }
        int pop(int sn) {
            int i = top[sn];
            if (i == -1) return -1;
            top[sn] = next[i];
            next[i] = free;
            free = i;
            return arr[i];
        }
    }

    public static void main(String[] args) {
        KStacks ks = new KStacks(3, 10);
        ks.push(15, 2); ks.push(45, 2);
        ks.push(17, 1); ks.push(49, 1); ks.push(39, 1);
        ks.push(11, 0); ks.push(9, 0); ks.push(7, 0);
        check(ks.pop(2), 45);
        check(ks.pop(1), 39);
        check(ks.pop(0), 7);
        check(ks.pop(2), 15);
        check(ks.pop(2), -1);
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
