/*
 * Problem   : User Input / Output
 * Sheets    : Striver A2Z #1 (Step 1.1: Things to Know in C++/Java/Python or any language)
 *
 * QUESTION
 * Read input from the user and print output. Learn `Scanner` for simple programs and `BufferedReader` + `StringTokenizer` for fast input in coding contests.
 *
 * APPROACH
 * `Scanner` is easy but slow for 10⁵+ numbers. `BufferedReader` reads whole lines; `StringTokenizer` splits them. For output, `StringBuilder` + one `System.out.print` is much faster than printing in a loop. Here the input comes from a string so the program runs without typing.
 *
 * COMPLEXITY: O(total characters) time
 *
 * Run: java Q001_UserInputOutput.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_UserInputOutput {
    static int[] readNumbers(String input) throws java.io.IOException {
        java.io.BufferedReader br = new java.io.BufferedReader(new java.io.StringReader(input));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = Integer.parseInt(st.nextToken());
        return a;
    }

    public static void main(String[] args) throws Exception {
        // Real programs use: new BufferedReader(new InputStreamReader(System.in))  or  new Scanner(System.in)
        int[] a = readNumbers("5\n10 20 30 40 50\n");
        check(a, new int[]{10, 20, 30, 40, 50});
        Scanner sc = new Scanner("Asha 21 8.75");
        String name = sc.next();
        int age = sc.nextInt();
        double cgpa = sc.nextDouble();
        check(name + " " + age + " " + cgpa, "Asha 21 8.75");
        StringBuilder out = new StringBuilder();
        for (int x : a) out.append(x * 2).append(' ');
        System.out.println(out.toString().trim());
        System.out.printf("formatted: %-6s|%5d|%.2f%n", name, age, cgpa);
        check(String.format("%05d", 42), "00042");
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
