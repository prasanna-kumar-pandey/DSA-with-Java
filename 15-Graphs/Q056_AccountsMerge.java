/*
 * Problem   : Accounts merge
 * Sheets    : Striver A2Z #376 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems)
 * Practice  : https://leetcode.com/problems/accounts-merge/
 *
 * QUESTION
 * Accounts are [name, email1, email2, …]. Accounts sharing an email belong to the same person. Merge them; emails sorted.
 *
 * APPROACH
 * DSU over account indexes: map each email to the first account that had it and union later accounts with it. Then group emails by root account, sort, and prefix the name.
 *
 * COMPLEXITY: Time O(N α + E log E) for E emails, Space O(E)
 *
 * Run: java Q056_AccountsMerge.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q056_AccountsMerge {
    static int[] parent;
    static int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }

    static List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        Map<String, Integer> owner = new HashMap<>();
        for (int i = 0; i < n; i++)
            for (String e : accounts.get(i).subList(1, accounts.get(i).size())) {
                Integer o = owner.putIfAbsent(e, i);
                if (o != null) parent[find(i)] = find(o);
            }
        Map<Integer, TreeSet<String>> groups = new TreeMap<>();
        owner.forEach((e, i) -> groups.computeIfAbsent(find(i), k -> new TreeSet<>()).add(e));
        List<List<String>> res = new ArrayList<>();
        groups.forEach((root, emails) -> { List<String> l = new ArrayList<>(); l.add(accounts.get(root).get(0)); l.addAll(emails); res.add(l); });
        res.sort(Comparator.comparing((List<String> l) -> l.get(0)).thenComparing(l -> l.get(1)));
        return res;
    }

    public static void main(String[] args) {
        List<List<String>> acc = List.of(
            List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"),
            List.of("John", "johnsmith@mail.com", "john00@mail.com"),
            List.of("Mary", "mary@mail.com"),
            List.of("John", "johnnybravo@mail.com"));
        check(accountsMerge(acc), List.of(
            List.of("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"),
            List.of("John", "johnnybravo@mail.com"),
            List.of("Mary", "mary@mail.com")));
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
