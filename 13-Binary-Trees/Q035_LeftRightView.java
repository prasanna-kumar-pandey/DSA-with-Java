/*
 * Problem   : Right/Left View of Binary Tree
 * Sheets    : Striver A2Z #297 (Step 13.2: Medium Problems) · Love Babbar 450 #170 (Binary Trees) · Love Babbar 450 #171 (Binary Trees)
 * Practice  : https://leetcode.com/problems/binary-tree-right-side-view/
 *
 * QUESTION
 * Return the right side view (last node of each level) and the left view (first node of each level).
 *
 * APPROACH
 * DFS with depth: for the right view visit right before left and record a node when depth == result size (first node seen at that depth). Mirror for the left view.
 *
 * COMPLEXITY: Time O(n), Space O(h)
 *
 * Run: java Q035_LeftRightView.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_LeftRightView {
    static void right(TreeNode n, int d, List<Integer> out) {
        if (n == null) return;
        if (d == out.size()) out.add(n.val);
        right(n.right, d + 1, out);
        right(n.left, d + 1, out);
    }

    static void left(TreeNode n, int d, List<Integer> out) {
        if (n == null) return;
        if (d == out.size()) out.add(n.val);
        left(n.left, d + 1, out);
        left(n.right, d + 1, out);
    }

    public static void main(String[] args) {
        TreeNode t = tree(1, 2, 3, null, 5, null, 4);
        List<Integer> r = new ArrayList<>(), l = new ArrayList<>();
        right(t, 0, r);
        left(t, 0, l);
        check(r, List.of(1, 3, 4));
        check(l, List.of(1, 2, 5));
        List<Integer> l2 = new ArrayList<>();
        left(tree(4, 5, 2, null, null, 3, 1, 6, 7), 0, l2);
        check(l2, List.of(4, 5, 3, 6));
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
