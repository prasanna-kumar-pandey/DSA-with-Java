/*
 * Problem   : Construct Binary Tree from inorder and preorder
 * Sheets    : Striver A2Z #307 (Step 13.3: Hard Problems) · Love Babbar 450 #181 (Binary Trees)
 * Practice  : https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
 *
 * QUESTION
 * Construct a binary tree from its pre-order and in-order traversals (distinct values).
 *
 * APPROACH
 * The first pre-order value is the root; its position in the in-order (found with a HashMap) splits left and right subtrees. Recurse with index ranges, consuming pre-order from left to right.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q045_BuildTreePreIn.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q045_BuildTreePreIn {
    static int preIdx;

    static TreeNode build(int[] pre, Map<Integer, Integer> pos, int lo, int hi) {
        if (lo > hi) return null;
        TreeNode root = new TreeNode(pre[preIdx++]);
        int m = pos.get(root.val);
        root.left = build(pre, pos, lo, m - 1);
        root.right = build(pre, pos, m + 1, hi);
        return root;
    }

    static TreeNode buildTree(int[] pre, int[] in) {
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < in.length; i++) pos.put(in[i], i);
        preIdx = 0;
        return build(pre, pos, 0, in.length - 1);
    }

    public static void main(String[] args) {
        check(levelOrder(buildTree(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7})), "[3, 9, 20, null, null, 15, 7]");
        check(levelOrder(buildTree(new int[]{-1}, new int[]{-1})), "[-1]");
        check(levelOrder(buildTree(new int[]{1, 2, 4, 5, 3}, new int[]{4, 2, 5, 1, 3})), "[1, 2, 3, 4, 5]");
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
