/*
 * Problem   : Introduction to Bit Manipulation [Theory]
 * Sheets    : Striver A2Z #179 (Step 8.1: Learn Bit Manipulation)
 *
 * QUESTION
 * Learn binary conversion, the bitwise operators (&, |, ^, ~, <<, >>, >>>) and two's complement representation of negative numbers.
 *
 * APPROACH
 * Decimal → binary: repeatedly take n % 2 and divide by 2 (read the remainders backwards). Binary → decimal: Σ bit·2^i. Negative numbers: invert all bits and add 1 (two's complement), so -1 is all 1s.
 *
 * COMPLEXITY: O(log n) per conversion
 *
 * Run: java Q001_BitManipulationIntro.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_BitManipulationIntro {
    static String toBinary(int n) {
        if (n == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (n > 0) { sb.append(n % 2); n /= 2; }
        return sb.reverse().toString();
    }

    static int toDecimal(String b) {
        int v = 0;
        for (char c : b.toCharArray()) v = v * 2 + (c - '0');
        return v;
    }

    public static void main(String[] args) {
        check(toBinary(13), "1101");
        check(toDecimal("1101"), 13);
        check(5 & 3, 1);                                  // 101 & 011 = 001
        check(5 | 3, 7);                                  // 111
        check(5 ^ 3, 6);                                  // 110
        check(~5, -6);                                    // two's complement: ~x = -x - 1
        check(5 << 2, 20);                                // multiply by 4
        check(-20 >> 2, -5);                              // arithmetic shift keeps the sign
        check(-1 >>> 28, 15);                             // logical shift fills zeros
        check(Integer.toBinaryString(-1).length(), 32);
        check(Integer.toBinaryString(-6), "11111111111111111111111111111010");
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
