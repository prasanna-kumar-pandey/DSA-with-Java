/*
 * Problem   : Function to find Number of customers who could not get a computer
 * Sheets    : Love Babbar 450 #86 (String)
 *
 * QUESTION
 * A cafe has n computers. A string lists customers by letter: the first occurrence is arrival, the second is departure. A customer who arrives when all computers are busy leaves immediately. Count such customers.
 *
 * APPROACH
 * Track each customer's state: 0 not present, 1 seated, 2 turned away. On arrival seat them if a computer is free, else count them and mark 2. On the second occurrence free the computer if they were seated.
 *
 * COMPLEXITY: Time O(len), Space O(26)
 *
 * Run: java Q036_CustomersWithoutComputer.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q036_CustomersWithoutComputer {
    static int runCustomerSimulation(int n, String seq) {
        int[] state = new int[26];
        int occupied = 0, away = 0;
        for (char ch : seq.toCharArray()) {
            int c = ch - 'A';
            if (state[c] == 0) {
                if (occupied < n) { state[c] = 1; occupied++; } else { state[c] = 2; away++; }
            } else {
                if (state[c] == 1) occupied--;
                state[c] = 0;
            }
        }
        return away;
    }

    public static void main(String[] args) {
        check(runCustomerSimulation(2, "ABBAJJKZKZ"), 0);
        check(runCustomerSimulation(3, "GACCBDDBAGEE"), 1);
        check(runCustomerSimulation(3, "GACCBGDDBAEE"), 0);
        check(runCustomerSimulation(1, "ABCBCA"), 2);
        check(runCustomerSimulation(1, "ABCBCADEED"), 3);          // B, C and E are turned away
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
