/*
 * Problem   : Kth Ancestor of node in a Binary tree
 * Sheets    : Love Babbar 450 #194 (Binary Trees)
 *
 * QUESTION
 * Find the k-th ancestor of a node in a binary tree (-1 if it does not exist).
 *
 * APPROACH
 * Find the root-to-node path with DFS; the k-th ancestor is k positions before the node on that path.
 *
 * COMPLEXITY: Time O(n), Space O(height)
 *
 * Run: java Q030_KthAncestor.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_KthAncestor {
    static boolean path(TreeNode n, int v, List<Integer> p) {
        if (n == null) return false;
        p.add(n.val);
        if (n.val == v || path(n.left, v, p) || path(n.right, v, p)) return true;
        p.remove(p.size() - 1);
        return false;
    }

    static int kthAncestor(TreeNode root, int k, int node) {
        List<Integer> p = new ArrayList<>();
        if (!path(root, node, p)) return -1;
        int i = p.size() - 1 - k;
        return i >= 0 ? p.get(i) : -1;
    }

    public static void main(String[] args) {
        TreeNode r = tree(1, 2, 3, 4, 5);
        check(kthAncestor(r, 2, 4), 1);
        check(kthAncestor(r, 1, 5), 2);
        check(kthAncestor(r, 3, 4), -1);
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
