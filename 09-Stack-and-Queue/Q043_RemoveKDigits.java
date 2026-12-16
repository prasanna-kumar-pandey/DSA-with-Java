/*
 * Problem   : Remove k Digits
 * Sheets    : Striver A2Z #220 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp])
 * Practice  : https://leetcode.com/problems/remove-k-digits/
 *
 * QUESTION
 * Remove k digits from a number string to make the smallest possible number (no leading zeros; "0" if empty).
 *
 * APPROACH
 * Greedy with a monotonic increasing stack: while the previous digit is larger than the current one and removals remain, remove it. Remove remaining k from the end, then strip leading zeros.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q043_RemoveKDigits.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q043_RemoveKDigits {
    static String removeKdigits(String num, int k) {
        StringBuilder st = new StringBuilder();
        for (char c : num.toCharArray()) {
            while (k > 0 && st.length() > 0 && st.charAt(st.length() - 1) > c) { st.deleteCharAt(st.length() - 1); k--; }
            st.append(c);
        }
        st.setLength(st.length() - k);
        int i = 0;
        while (i < st.length() - 1 && st.charAt(i) == '0') i++;
        String res = st.substring(i);
        return res.isEmpty() ? "0" : res;
    }

    public static void main(String[] args) {
        check(removeKdigits("1432219", 3), "1219");
        check(removeKdigits("10200", 1), "200");
        check(removeKdigits("10", 2), "0");
        check(removeKdigits("112", 1), "11");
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
