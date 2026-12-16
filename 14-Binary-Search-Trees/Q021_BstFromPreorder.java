/*
 * Problem   : Construct a BST from a preorder traversal
 * Sheets    : Striver A2Z #323 (Step 14.2: Practice Problems) · Love Babbar 450 #204 (Binary Search Trees)
 * Practice  : https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/
 *
 * QUESTION
 * Construct a BST from its pre-order traversal.
 *
 * APPROACH
 * Recursive with an upper bound: take the next pre-order value if it is below the bound, build its left subtree with bound = value and its right subtree with the parent's bound. Each value is consumed once.
 *
 * COMPLEXITY: Time O(n), Space O(h)
 *
 * Run: java Q021_BstFromPreorder.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_BstFromPreorder {
    static int idx;

    static TreeNode build(int[] pre, int bound) {
        if (idx == pre.length || pre[idx] > bound) return null;
        TreeNode n = new TreeNode(pre[idx++]);
        n.left = build(pre, n.val);
        n.right = build(pre, bound);
        return n;
    }

    static TreeNode bstFromPreorder(int[] pre) { idx = 0; return build(pre, Integer.MAX_VALUE); }

    public static void main(String[] args) {
        check(levelOrder(bstFromPreorder(new int[]{8, 5, 1, 7, 10, 12})), "[8, 5, 10, 1, 7, null, 12]");
        check(levelOrder(bstFromPreorder(new int[]{1, 3})), "[1, null, 3]");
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
