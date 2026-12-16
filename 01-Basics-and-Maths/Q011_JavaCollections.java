/*
 * Problem   : Java Collections or C++ STL
 * Sheets    : Striver A2Z #11 (Step 1.3: Learn STL/Java-Collections or similar thing in your language)
 * Practice  : https://takeuforward.org/c/c-stl-tutorial-most-frequent-used-stl-containers/
 *
 * QUESTION
 * Learn the Java Collections Framework — the Java equivalent of C++ STL — that every DSA solution uses: ArrayList, LinkedList, ArrayDeque (stack/queue), PriorityQueue (heap), HashMap/HashSet, TreeMap/TreeSet, and the Arrays/Collections helpers.
 *
 * APPROACH
 * | Need | Class | Key operations (cost) |
 * |------|-------|----------------------|
 * | dynamic array | `ArrayList` | get/set O(1), add at end O(1) amortised |
 * | stack / queue / deque | `ArrayDeque` | push/pop/offer/poll O(1) |
 * | min-heap (max with reverse order) | `PriorityQueue` | offer/poll O(log n), peek O(1) |
 * | unordered map / set | `HashMap`, `HashSet` | O(1) average |
 * | sorted map / set | `TreeMap`, `TreeSet` | O(log n), floor/ceiling/first/last |
 * | insertion-ordered map | `LinkedHashMap` | O(1), keeps order (LRU cache) |
 * Avoid the old `Stack` and `Vector` classes; use `ArrayDeque`.
 *
 * COMPLEXITY: As in the table
 *
 * Run: java Q011_JavaCollections.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_JavaCollections {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(5, 3, 8));
        list.add(1);
        Collections.sort(list);
        check(list, List.of(1, 3, 5, 8));
        list.remove(Integer.valueOf(5));            // remove the value 5 (remove(int) removes an index)
        check(list, List.of(1, 3, 8));

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1); stack.push(2); stack.push(3);
        check(stack.pop(), 3);
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(1); queue.offer(2);
        check(queue.poll(), 1);

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(List.of(7, 2, 9, 4));
        check(minHeap.poll(), 2);
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.addAll(List.of(7, 2, 9, 4));
        check(maxHeap.poll(), 9);

        Map<String, Integer> freq = new HashMap<>();
        for (String w : "to be or not to be".split(" ")) freq.merge(w, 1, Integer::sum);
        check(freq.get("to"), 2);
        check(freq.getOrDefault("xyz", 0), 0);

        TreeMap<Integer, String> slabs = new TreeMap<>(Map.of(0, "low", 100, "mid", 300, "high"));
        check(slabs.floorEntry(250).getValue(), "mid");   // largest key <= 250
        check(slabs.ceilingKey(101), 300);
        TreeSet<Integer> ts = new TreeSet<>(List.of(10, 20, 30));
        check(ts.higher(20), 30);
        check(ts.first() + ts.last(), 40);

        Set<Integer> seen = new HashSet<>();
        check(seen.add(4), true);
        check(seen.add(4), false);

        int[] arr = {5, 1, 4};
        Arrays.sort(arr);
        check(arr, new int[]{1, 4, 5});
        check(Arrays.binarySearch(arr, 4), 1);
        Integer[] boxed = {5, 1, 4};
        Arrays.sort(boxed, (a, b) -> b - a);            // custom order needs objects
        check(boxed, new Integer[]{5, 4, 1});
        int[][] pairs = {{3, 1}, {1, 2}, {2, 0}};
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));   // sort by second value
        check(pairs, new int[][]{{2, 0}, {3, 1}, {1, 2}});
        check(IntStream.of(arr).sum(), 10);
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
