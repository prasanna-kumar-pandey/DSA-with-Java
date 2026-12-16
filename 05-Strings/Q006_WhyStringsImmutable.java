/*
 * Problem   : Why strings are immutable in Java?
 * Sheets    : Love Babbar 450 #50 (String)
 *
 * QUESTION
 * Why are Strings immutable in Java? Demonstrate the consequences.
 *
 * APPROACH
 * Reasons: (1) the **string pool** — literals are shared, so changing one would change all users; (2) **security** — class names, file paths, URLs and keys cannot be changed after validation; (3) **thread safety** — immutable objects need no locking; (4) the **hash code is cached**, which makes Strings fast HashMap keys. Every "modifying" method (concat, replace, toUpperCase…) returns a new object. Use StringBuilder for repeated modification.
 *
 * COMPLEXITY: Concatenation in a loop with + is O(n²); StringBuilder is O(n)
 *
 * Run: java Q006_WhyStringsImmutable.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_WhyStringsImmutable {
    public static void main(String[] args) {
        String a = "java", b = "java";
        check(a == b, true);                          // both literals point to the same pooled object
        String c = new String("java");
        check(a == c, false);                         // new String creates a separate object...
        check(a == c.intern(), true);                 // ...intern() returns the pooled one
        String d = a.concat(" rocks");
        check(a, "java");                             // the original is unchanged
        check(d, "java rocks");
        String e = a.toUpperCase();
        check(a + " " + e, "java JAVA");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) sb.append(i);     // mutable, no new object per append
        check(sb.toString(), "01234");
        Map<String, Integer> m = new HashMap<>();
        m.put(a, 1);
        check(m.get("java"), 1);                      // safe as a key: its hash can never change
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
