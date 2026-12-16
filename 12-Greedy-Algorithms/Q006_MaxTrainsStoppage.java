/*
 * Problem   : Maximum trains for which stoppage can be provided
 * Sheets    : Love Babbar 450 #225 (Greedy)
 *
 * QUESTION
 * A station has n platforms. Each train has an arrival time, a departure time and the platform it wants. A platform can hold one train at a time. Maximise the number of trains that can stop.
 *
 * APPROACH
 * Platforms are independent: for each platform run activity selection — sort its trains by departure and greedily take a train whose arrival is not earlier than the last chosen departure.
 *
 * COMPLEXITY: Time O(m log m), Space O(m)
 *
 * Run: java Q006_MaxTrainsStoppage.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_MaxTrainsStoppage {
    static int maxStop(int n, int[][] trains) {
        List<List<int[]>> byPlatform = new ArrayList<>();
        for (int i = 0; i <= n; i++) byPlatform.add(new ArrayList<>());
        for (int[] t : trains) byPlatform.get(t[2]).add(t);
        int count = 0;
        for (List<int[]> list : byPlatform) {
            list.sort(Comparator.comparingInt(t -> t[1]));
            int lastDep = -1;
            for (int[] t : list) if (t[0] >= lastDep) { count++; lastDep = t[1]; }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] trains = {{1000, 1030, 1}, {1010, 1020, 1}, {1025, 1040, 1}, {1130, 1145, 2}, {1130, 1140, 2}};
        check(maxStop(3, trains), 3);                      // platform 1: 1010-1020 and 1025-1040; platform 2: one train
        check(maxStop(2, new int[][]{{900, 930, 1}, {930, 1000, 1}, {900, 1000, 2}}), 3);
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
