/*
 * Problem   : Task Scheduler
 * Sheets    : Striver A2Z #250 (Step 11.2: Medium Problems)
 * Practice  : https://leetcode.com/problems/task-scheduler/
 *
 * QUESTION
 * CPU tasks (letters) each take one unit; the same task needs a gap of n units between runs. Return the minimum total time.
 *
 * APPROACH
 * Let maxF be the highest frequency and countMax how many tasks have it. The frame (maxF − 1) × (n + 1) + countMax is needed; if there are more tasks than that, no idle time is needed and the answer is the number of tasks.
 *
 * COMPLEXITY: Time O(T), Space O(26)
 *
 * Run: java Q016_TaskScheduler.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_TaskScheduler {
    static int leastInterval(char[] tasks, int n) {
        int[] f = new int[26];
        for (char c : tasks) f[c - 'A']++;
        int maxF = Arrays.stream(f).max().getAsInt(), countMax = 0;
        for (int x : f) if (x == maxF) countMax++;
        return Math.max(tasks.length, (maxF - 1) * (n + 1) + countMax);
    }

    public static void main(String[] args) {
        check(leastInterval("AAABBB".toCharArray(), 2), 8);
        check(leastInterval("ACABDB".toCharArray(), 1), 6);
        check(leastInterval("AAABBB".toCharArray(), 3), 10);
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
