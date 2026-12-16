/*
 * Problem   : Preorder, Inorder, and Postorder Traversal in one Traversal
 * Sheets    : Striver A2Z #286 (Step 13.1: Traversals)
 * Practice  : https://takeuforward.org/data-structure/preorder-inorder-postorder-traversals-in-one-traversal/
 *
 * QUESTION
 * Produce pre-order, in-order and post-order lists in a single traversal.
 *
 * APPROACH
 * Stack of (node, state). State 1: add to pre-order, push (node, 2) and the left child. State 2: add to in-order, push (node, 3) and the right child. State 3: add to post-order.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q013_AllTraversalsOnePass.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_AllTraversalsOnePass {
    static List<List<Integer>> allTraversals(TreeNode root) {
        List<Integer> pre = new ArrayList<>(), in = new ArrayList<>(), post = new ArrayList<>();
        Deque<Object[]> st = new ArrayDeque<>();
        if (root != null) st.push(new Object[]{root, 1});
        while (!st.isEmpty()) {
            Object[] top = st.pop();
            TreeNode n = (TreeNode) top[0];
            int state = (int) top[1];
            if (state == 1) {
                pre.add(n.val);
                st.push(new Object[]{n, 2});
                if (n.left != null) st.push(new Object[]{n.left, 1});
            } else if (state == 2) {
                in.add(n.val);
                st.push(new Object[]{n, 3});
                if (n.right != null) st.push(new Object[]{n.right, 1});
            } else post.add(n.val);
        }
        return List.of(pre, in, post);
    }

    public static void main(String[] args) {
        check(allTraversals(tree(1, 2, 3, 4, 5, 6, 7)), List.of(List.of(1, 2, 4, 5, 3, 6, 7), List.of(4, 2, 5, 1, 6, 3, 7), List.of(4, 5, 2, 6, 7, 3, 1)));
        check(allTraversals(tree(1, 2, null, 3)), List.of(List.of(1, 2, 3), List.of(3, 2, 1), List.of(3, 2, 1)));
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
