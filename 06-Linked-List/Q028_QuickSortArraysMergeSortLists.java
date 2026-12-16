/*
 * Problem   : Why Quicksort is preferred for. Arrays and Merge Sort for LinkedLists ?
 * Sheets    : Love Babbar 450 #152 (LinkedList)
 *
 * QUESTION
 * Why is quicksort preferred for arrays and merge sort for linked lists?
 *
 * APPROACH
 * **Arrays:** quicksort sorts in place (O(log n) stack), has excellent cache locality and small constants; merge sort needs an O(n) buffer. **Linked lists:** quicksort's random access/partition swaps are awkward, while merge sort only needs sequential access, merges by relinking nodes with O(1) extra space, and finding the middle is easy with slow/fast pointers. Merge sort is also stable and always O(n log n). Both versions are implemented below and checked against each other.
 *
 * COMPLEXITY: Both O(n log n) average; quicksort O(n²) worst; list merge sort O(1) extra space
 *
 * Run: java Q028_QuickSortArraysMergeSortLists.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_QuickSortArraysMergeSortLists {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = a[(lo + hi) >>> 1], i = lo, j = hi;
        while (i <= j) {
            while (a[i] < p) i++;
            while (a[j] > p) j--;
            if (i <= j) { int t = a[i]; a[i++] = a[j]; a[j--] = t; }
        }
        quickSort(a, lo, j);
        quickSort(a, i, hi);
    }

    static Node mergeSort(Node h) {
        if (h == null || h.next == null) return h;
        Node slow = h, fast = h.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        Node right = slow.next;
        slow.next = null;
        Node a = mergeSort(h), b = mergeSort(right), d = new Node(0), t = d;
        while (a != null && b != null) {
            if (a.val <= b.val) { t.next = a; a = a.next; } else { t.next = b; b = b.next; }
            t = t.next;
        }
        t.next = a != null ? a : b;
        return d.next;
    }

    public static void main(String[] args) {
        int[] data = new Random(15).ints(5000, 0, 1000).toArray();
        int[] arr = data.clone();
        quickSort(arr, 0, arr.length - 1);
        Node d = new Node(0), t = d;
        for (int x : data) { t.next = new Node(x); t = t.next; }
        Node sorted = mergeSort(d.next);
        int i = 0;
        for (Node c = sorted; c != null; c = c.next) if (c.val != arr[i++]) throw new AssertionError();
        check(i, data.length);
        System.out.println("  array quicksort and list merge sort agree on 5000 values   [OK]");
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
