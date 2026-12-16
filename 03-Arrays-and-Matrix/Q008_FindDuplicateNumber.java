/*
 * Problem   : find duplicate in an array of N+1 Integers
 * Sheets    : Love Babbar 450 #11 (Array)
 *
 * QUESTION
 * An array of n + 1 integers in [1, n] has exactly one repeated number (possibly repeated many times). Find it without modifying the array and with O(1) extra space.
 *
 * APPROACH
 * Treat i → a[i] as a linked list; the duplicate is the entrance of the cycle. Floyd's tortoise and hare: meet inside the cycle, then move one pointer back to the start; they meet again at the entrance.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q008_FindDuplicateNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_FindDuplicateNumber {
    static int findDuplicate(int[] a) {
        int slow = a[0], fast = a[0];
        do { slow = a[slow]; fast = a[a[fast]]; } while (slow != fast);
        slow = a[0];
        while (slow != fast) { slow = a[slow]; fast = a[fast]; }
        return slow;
    }

    public static void main(String[] args) {
        check(findDuplicate(new int[]{1, 3, 4, 2, 2}), 2);
        check(findDuplicate(new int[]{3, 1, 3, 4, 2}), 3);
        check(findDuplicate(new int[]{2, 2, 2, 2, 2}), 2);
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
