/*
 * Problem   : Implement Queue using Arrays
 * Sheets    : Striver A2Z #198 (Step 9.1: Learning) · Love Babbar 450 #274 (Stacks & Queues) · Love Babbar 450 #297 (Stacks & Queues)
 * Practice  : https://takeuforward.org/data-structure/implement-queue-using-array/
 *
 * QUESTION
 * Implement a queue (push to the rear, pop from the front) with a fixed-size array, as a circular queue so freed slots are reused.
 *
 * APPROACH
 * Keep front index and count. Rear position = (front + count) % capacity. pop advances front = (front + 1) % capacity.
 *
 * COMPLEXITY: Every operation O(1); Space O(capacity)
 *
 * Run: java Q003_QueueUsingArray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_QueueUsingArray {
    static class CircularQueue {
        private final int[] a;
        private int front = 0, count = 0;
        CircularQueue(int capacity) { a = new int[capacity]; }
        boolean push(int x) { if (count == a.length) return false; a[(front + count) % a.length] = x; count++; return true; }
        int pop() { if (count == 0) return -1; int x = a[front]; front = (front + 1) % a.length; count--; return x; }
        int peek() { return count == 0 ? -1 : a[front]; }
        int size() { return count; }
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(3);
        check(q.push(1), true);
        check(q.push(2), true);
        check(q.push(3), true);
        check(q.push(4), false);                         // full
        check(q.pop(), 1);
        check(q.push(4), true);                          // reuses the freed slot
        check(q.pop() + "," + q.pop() + "," + q.pop(), "2,3,4");
        check(q.pop(), -1);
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
