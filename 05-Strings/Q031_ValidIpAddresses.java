/*
 * Problem   : Program to generate all possible valid IP addresses from given  string.
 * Sheets    : Love Babbar 450 #78 (String)
 *
 * QUESTION
 * Generate all valid IPv4 addresses that can be formed by inserting three dots into a digit string.
 *
 * APPROACH
 * Backtracking over 4 parts of length 1–3; a part is valid if it is ≤ 255 and has no leading zero (unless it is exactly "0").
 *
 * COMPLEXITY: Time O(3^4 · n), Space O(n)
 *
 * Run: java Q031_ValidIpAddresses.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_ValidIpAddresses {
    static List<String> restoreIpAddresses(String s) {
        List<String> out = new ArrayList<>();
        build(s, 0, new ArrayList<>(), out);
        return out;
    }

    static void build(String s, int pos, List<String> parts, List<String> out) {
        if (parts.size() == 4) { if (pos == s.length()) out.add(String.join(".", parts)); return; }
        for (int len = 1; len <= 3 && pos + len <= s.length(); len++) {
            String p = s.substring(pos, pos + len);
            if ((p.length() > 1 && p.charAt(0) == '0') || Integer.parseInt(p) > 255) continue;
            parts.add(p);
            build(s, pos + len, parts, out);
            parts.remove(parts.size() - 1);
        }
    }

    public static void main(String[] args) {
        check(restoreIpAddresses("25525511135"), List.of("255.255.11.135", "255.255.111.35"));
        check(restoreIpAddresses("0000"), List.of("0.0.0.0"));
        check(restoreIpAddresses("101023"), List.of("1.0.10.23", "1.0.102.3", "10.1.0.23", "10.10.2.3", "101.0.2.3"));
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
