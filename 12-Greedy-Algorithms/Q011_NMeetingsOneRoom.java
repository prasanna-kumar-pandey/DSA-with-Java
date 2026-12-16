/*
 * Problem   : N meetings in one room
 * Sheets    : Striver A2Z #263 (Step 12.2: Medium/Hard) · Love Babbar 450 #219 (Greedy) · Love Babbar 450 #232 (Greedy)
 * Practice  : https://takeuforward.org/data-structure/n-meetings-in-one-room/
 *
 * QUESTION
 * Meetings have start and end times; one room. Select the maximum number of non-overlapping meetings (a meeting cannot start at the exact end time of the previous one). The activity selection problem is the same.
 *
 * APPROACH
 * Sort by end time and greedily pick each meeting that starts after the last picked one ends — finishing early leaves the most room for the rest.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q011_NMeetingsOneRoom.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_NMeetingsOneRoom {
    static List<Integer> maxMeetings(int[] start, int[] end) {
        Integer[] idx = new Integer[start.length];
        for (int i = 0; i < idx.length; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> end[a] != end[b] ? end[a] - end[b] : a - b);
        List<Integer> picked = new ArrayList<>();
        int lastEnd = Integer.MIN_VALUE;
        for (int i : idx) if (start[i] > lastEnd) { picked.add(i + 1); lastEnd = end[i]; }
        return picked;
    }

    public static void main(String[] args) {
        check(maxMeetings(new int[]{1, 3, 0, 5, 8, 5}, new int[]{2, 4, 6, 7, 9, 9}), List.of(1, 2, 4, 5));
        check(maxMeetings(new int[]{10, 12, 20}, new int[]{20, 25, 30}).size(), 1);
        check(maxMeetings(new int[]{1, 3, 2, 5}, new int[]{2, 4, 3, 6}).size(), 3);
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
