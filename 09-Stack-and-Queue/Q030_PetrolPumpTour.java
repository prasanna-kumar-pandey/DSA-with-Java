/*
 * Problem   : Find the first circular tour that visits all Petrol Pumps
 * Sheets    : Love Babbar 450 #302 (Stacks & Queues)
 *
 * QUESTION
 * Petrol pumps on a circle give petrol[i] and the next pump is distance[i] away (1 unit per km). Find the first pump from which a full circle can be completed, or -1.
 *
 * APPROACH
 * If total petrol ≥ total distance a solution exists. Scan once with a running balance; whenever it drops below zero no pump between the current start and here can work, so start again at the next pump.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q030_PetrolPumpTour.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_PetrolPumpTour {
    static int tour(int[] petrol, int[] dist) {
        int start = 0, balance = 0, total = 0;
        for (int i = 0; i < petrol.length; i++) {
            int g = petrol[i] - dist[i];
            total += g;
            balance += g;
            if (balance < 0) { start = i + 1; balance = 0; }
        }
        return total >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        check(tour(new int[]{4, 6, 7, 4}, new int[]{6, 5, 3, 5}), 1);
        check(tour(new int[]{6, 3, 7}, new int[]{4, 6, 3}), 2);
        check(tour(new int[]{1, 1}, new int[]{2, 2}), -1);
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
