/*
 * Problem   : Functions (Pass by Reference and Value)
 * Sheets    : Striver A2Z #8 (Step 1.1: Things to Know in C++/Java/Python or any language)
 *
 * QUESTION
 * Understand how Java passes arguments to methods: is it pass by value or pass by reference?
 *
 * APPROACH
 * Java is **always pass by value**. For primitives the value is copied, so changes inside the method are lost. For objects the *reference* is copied, so the method can change the object's contents (an array element, a list), but reassigning the parameter does not affect the caller.
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q008_FunctionsPassByValue.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_FunctionsPassByValue {
    static void tryChange(int x) { x = 100; }
    static void changeArray(int[] a) { a[0] = 100; }
    static void reassignArray(int[] a) { a = new int[]{-1}; }
    static void swapWrong(int a, int b) { int t = a; a = b; b = t; }
    static void swapInArray(int[] arr, int i, int j) { int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }

    public static void main(String[] args) {
        int x = 5;
        tryChange(x);
        check(x, 5);
        int[] arr = {1, 2, 3};
        changeArray(arr);
        check(arr, new int[]{100, 2, 3});
        reassignArray(arr);
        check(arr, new int[]{100, 2, 3});
        int p = 1, q = 2;
        swapWrong(p, q);
        check(p + "," + q, "1,2");
        swapInArray(arr, 0, 2);
        check(arr, new int[]{3, 2, 100});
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
