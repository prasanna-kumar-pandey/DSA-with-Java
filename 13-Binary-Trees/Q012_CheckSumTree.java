/*
 * Problem   : Check if Binary tree is Sum tree or not
 * Sheets    : Love Babbar 450 #183 (Binary Trees)
 *
 * QUESTION
 * Check whether a binary tree is a Sum Tree: every non-leaf node equals the sum of all nodes in its left and right subtrees (leaves and the empty tree are Sum Trees).
 *
 * APPROACH
 * One postorder pass returning the subtree sum, or −1 (impossible for valid sums here since we use a separate flag) — we return the sum and set a flag when a node fails.
 *
 * COMPLEXITY: Time O(n), Space O(height)
 *
 * Run: java Q012_CheckSumTree.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_CheckSumTree {
    static boolean ok;

    static int sum(TreeNode n) {
        if (n == null) return 0;
        if (n.left == null && n.right == null) return n.val;
        int l = sum(n.left), r = sum(n.right);
        if (n.val != l + r) ok = false;
        return n.val + l + r;
    }

    static boolean isSumTree(TreeNode root) { ok = true; sum(root); return ok; }

    public static void main(String[] args) {
        check(isSumTree(tree(3, 1, 2)), true);
        check(isSumTree(tree(10, 20, 30, 10, 10)), false);
        check(isSumTree(tree(26, 10, 3, 4, 6, null, 3)), true);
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
