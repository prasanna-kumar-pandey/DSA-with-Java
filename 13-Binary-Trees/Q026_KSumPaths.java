/*
 * Problem   : Print all "K" Sum paths in a Binary tree
 * Sheets    : Love Babbar 450 #191 (Binary Trees)
 *
 * QUESTION
 * Count the downward paths (from any node to any descendant, at least one node) whose values sum to k.
 *
 * APPROACH
 * Prefix sums along the current root-to-node path stored in a HashMap of counts: at each node add count[prefix − k], recurse, then remove the prefix (backtrack).
 *
 * COMPLEXITY: Time O(n), Space O(height)
 *
 * Run: java Q026_KSumPaths.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_KSumPaths {
    static int count(TreeNode n, long prefix, int k, Map<Long, Integer> seen) {
        if (n == null) return 0;
        prefix += n.val;
        int res = seen.getOrDefault(prefix - k, 0);
        seen.merge(prefix, 1, Integer::sum);
        res += count(n.left, prefix, k, seen) + count(n.right, prefix, k, seen);
        seen.merge(prefix, -1, Integer::sum);
        return res;
    }

    static int sumK(TreeNode root, int k) { Map<Long, Integer> m = new HashMap<>(); m.put(0L, 1); return count(root, 0, k, m); }

    static int brute(TreeNode n, int k) {
        if (n == null) return 0;
        return from(n, 0, k) + brute(n.left, k) + brute(n.right, k);
    }

    static int from(TreeNode n, int s, int k) { if (n == null) return 0; s += n.val; return (s == k ? 1 : 0) + from(n.left, s, k) + from(n.right, s, k); }

    public static void main(String[] args) {
        check(sumK(tree(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1), 8), 3);
        TreeNode t = tree(1, 3, -1, 2, 1, 4, 5, null, null, 1, null, 1, 2, null, 6);
        check(sumK(t, 5), brute(t, 5));
        System.out.println("  paths with sum 5 in the second tree: " + sumK(t, 5));
    }
    // ===== binary tree node + helpers: tree(1, 2, null, 3) builds a tree from level order (null = no child) =====
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }
    static TreeNode tree(Integer... a) {
        if (a.length == 0 || a[0] == null) return null;
        TreeNode root = new TreeNode(a[0]);
        Deque<TreeNode> q = new ArrayDeque<>(List.of(root));
        for (int i = 1; i < a.length; ) {
            TreeNode cur = q.poll();
            if (i < a.length && a[i] != null) { cur.left = new TreeNode(a[i]); q.offer(cur.left); }
            i++;
            if (i < a.length && a[i] != null) { cur.right = new TreeNode(a[i]); q.offer(cur.right); }
            i++;
        }
        return root;
    }
    static String levelOrder(TreeNode root) {           // inverse of tree(...): "[1, 2, null, 3]"
        List<String> out = new ArrayList<>();
        Deque<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode n = q.poll();
            if (n == null) { out.add("null"); continue; }
            out.add(String.valueOf(n.val));
            q.offer(n.left);
            q.offer(n.right);
        }
        while (!out.isEmpty() && out.get(out.size() - 1).equals("null")) out.remove(out.size() - 1);
        return out.toString();
    }
    static TreeNode find(TreeNode root, int v) {
        if (root == null || root.val == v) return root;
        TreeNode l = find(root.left, v);
        return l != null ? l : find(root.right, v);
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
