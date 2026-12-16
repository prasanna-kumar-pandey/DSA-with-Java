/*
 * Problem   : Majority Element (n/3 times)
 * Sheets    : Striver A2Z #67 (Step 3.3: Hard) · Love Babbar 450 #25 (Array)
 * Practice  : https://leetcode.com/problems/majority-element-ii/
 *
 * QUESTION
 * Find all elements that appear more than ⌊n/3⌋ times (at most two exist). Love Babbar's generalisation: all elements appearing more than n/k times.
 *
 * APPROACH
 * Extended Moore's voting with two candidates and two counts, then a second pass to verify counts. For general k keep at most k - 1 candidates in a map (when full, decrement all), then verify — O(n·k).
 *
 * COMPLEXITY: n/3: Time O(n), Space O(1). n/k: Time O(n·k), Space O(k)
 *
 * Run: java Q046_MajorityElementNBy3.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q046_MajorityElementNBy3 {
    static List<Integer> majorityNBy3(int[] a) {
        int c1 = 0, c2 = 0, n1 = Integer.MIN_VALUE, n2 = Integer.MIN_VALUE;
        for (int x : a) {
            if (x == n1) c1++;
            else if (x == n2) c2++;
            else if (c1 == 0) { n1 = x; c1 = 1; }
            else if (c2 == 0) { n2 = x; c2 = 1; }
            else { c1--; c2--; }
        }
        int f1 = 0, f2 = 0;
        for (int x : a) { if (x == n1) f1++; else if (x == n2) f2++; }
        List<Integer> res = new ArrayList<>();
        if (f1 > a.length / 3) res.add(n1);
        if (f2 > a.length / 3) res.add(n2);
        Collections.sort(res);
        return res;
    }

    static List<Integer> moreThanNByK(int[] a, int k) {
        Map<Integer, Integer> cand = new HashMap<>();
        for (int x : a) {
            if (cand.containsKey(x)) cand.merge(x, 1, Integer::sum);
            else if (cand.size() < k - 1) cand.put(x, 1);
            else {
                Iterator<Map.Entry<Integer, Integer>> it = cand.entrySet().iterator();
                while (it.hasNext()) { var e = it.next(); if (e.getValue() == 1) it.remove(); else e.setValue(e.getValue() - 1); }
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int c : cand.keySet()) {
            int f = 0;
            for (int x : a) if (x == c) f++;
            if (f > a.length / k) res.add(c);
        }
        Collections.sort(res);
        return res;
    }

    public static void main(String[] args) {
        check(majorityNBy3(new int[]{3, 2, 3}), List.of(3));
        check(majorityNBy3(new int[]{1}), List.of(1));
        check(majorityNBy3(new int[]{1, 2}), List.of(1, 2));
        check(majorityNBy3(new int[]{1, 1, 1, 3, 3, 2, 2, 2}), List.of(1, 2));
        check(moreThanNByK(new int[]{3, 1, 2, 2, 1, 2, 3, 3}, 4), List.of(2, 3));
        check(moreThanNByK(new int[]{9, 8, 7, 9, 2, 9, 7}, 3), List.of(9));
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
