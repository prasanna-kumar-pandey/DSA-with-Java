/*
 * Problem   : Implement "n" queue in an array
 * Sheets    : Love Babbar 450 #296 (Stacks & Queues)
 *
 * QUESTION
 * Implement k queues in a single array of size n so that any queue can use any free slot.
 *
 * APPROACH
 * Like k stacks: front[k], rear[k], next[n] and a free list. Enqueue takes a free slot and links it after the rear; dequeue removes the front slot and returns it to the free list.
 *
 * COMPLEXITY: O(1) per operation, O(n + k) space
 *
 * Run: java Q022_NQueuesOneArray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_NQueuesOneArray {
    static class KQueues {
        final int[] arr, front, rear, next;
        int free = 0;
        KQueues(int k, int n) {
            arr = new int[n]; front = new int[k]; rear = new int[k]; next = new int[n];
            Arrays.fill(front, -1);
            for (int i = 0; i < n; i++) next[i] = i + 1 < n ? i + 1 : -1;
        }
        boolean enqueue(int x, int qn) {
            if (free == -1) return false;
            int i = free;
            free = next[i];
            if (front[qn] == -1) front[qn] = i; else next[rear[qn]] = i;
            next[i] = -1;
            rear[qn] = i;
            arr[i] = x;
            return true;
        }
        int dequeue(int qn) {
            int i = front[qn];
            if (i == -1) return -1;
            front[qn] = next[i];
            next[i] = free;
            free = i;
            return arr[i];
        }
    }

    public static void main(String[] args) {
        KQueues kq = new KQueues(3, 10);
        kq.enqueue(15, 2); kq.enqueue(45, 2);
        kq.enqueue(17, 1); kq.enqueue(49, 1); kq.enqueue(39, 1);
        kq.enqueue(11, 0); kq.enqueue(9, 0); kq.enqueue(7, 0);
        check(kq.dequeue(2), 15);
        check(kq.dequeue(1), 17);
        check(kq.dequeue(0), 11);
        check(kq.dequeue(2), 45);
        check(kq.dequeue(2), -1);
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
