/*
 * Problem   : Find K-th smallest/largest element in BST
 * Sheets    : Striver A2Z #320 (Step 14.2: Practice Problems) · Love Babbar 450 #208 (Binary Search Trees) · Love Babbar 450 #209 (Binary Search Trees)
 * Practice  : https://leetcode.com/problems/kth-smallest-element-in-a-bst/
 *
 * QUESTION
 * Find the k-th smallest and the k-th largest values in a BST.
 *
 * APPROACH
 * In-order traversal counts nodes in increasing order; stop at the k-th. For the k-th largest do a reverse in-order (right, node, left). Iterative with a stack so we can stop early.
 *
 * COMPLEXITY: Time O(h + k), Space O(h)
 *
 * Run: java Q015_KthSmallestLargestBst.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_KthSmallestLargestBst {
    static int kth(TreeNode root, int k, boolean smallest) {
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) { st.push(cur); cur = smallest ? cur.left : cur.right; }
            cur = st.pop();
            if (--k == 0) return cur.val;
            cur = smallest ? cur.right : cur.left;
        }
        return -1;
    }

    public static void main(String[] args) {
        TreeNode t = tree(5, 3, 6, 2, 4, null, null, 1);
        check(kth(t, 3, true), 3);
        check(kth(t, 1, true), 1);
        check(kth(t, 2, false), 5);
        check(kth(t, 6, false), 1);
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
