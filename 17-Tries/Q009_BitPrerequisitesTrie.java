/*
 * Problem   : Bit PreRequisites for TRIE Problems
 * Sheets    : Striver A2Z #443 (Step 17.2: Problems)
 *
 * QUESTION
 * Bit basics needed for binary-trie problems: read the i-th bit of a number, set it, and see why choosing the opposite bit from the top maximises XOR.
 *
 * APPROACH
 * `(x >> i) & 1` reads bit i; `x | (1 << i)` sets it. XOR of two bits is 1 when they differ, and a 1 at a higher bit outweighs all lower bits together (2^i > 2^i − 1), so the greedy choice from bit 31 down is optimal.
 *
 * COMPLEXITY: O(32) per number
 *
 * Run: java Q009_BitPrerequisitesTrie.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_BitPrerequisitesTrie {
    static int bit(int x, int i) { return (x >> i) & 1; }

    static String bits(int x, int width) {
        StringBuilder sb = new StringBuilder();
        for (int i = width - 1; i >= 0; i--) sb.append(bit(x, i));
        return sb.toString();
    }

    public static void main(String[] args) {
        check(bits(13, 4), "1101");
        check(bit(13, 1), 0);
        check(13 | (1 << 1), 15);
        check(5 ^ 3, 6);                       // 101 ^ 011 = 110
        check((1 << 4) > (1 << 4) - 1, true);  // a higher bit beats all lower bits together
        System.out.println("  13 = " + bits(13, 8) + ", 25 = " + bits(25, 8) + ", 13 ^ 25 = " + bits(13 ^ 25, 8));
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
