/*
 * Problem   : Post-order Traversal of Binary Tree
 * Sheets    : Striver A2Z #280 (Step 13.1: Traversals) · Striver A2Z #284 (Step 13.1: Traversals) · Striver A2Z #285 (Step 13.1: Traversals) · Love Babbar 450 #169 (Binary Trees)
 * Practice  : https://leetcode.com/problems/binary-tree-postorder-traversal/
 *
 * QUESTION
 * Post-order traversal (left, right, root) recursively, iteratively with two stacks, and iteratively with one stack.
 *
 * APPROACH
 * Two stacks: do a "root, right, left" traversal into stack 2, which reversed is left, right, root. One stack: walk left pushing nodes; peek the top — if it has an unvisited right child go there, else pop and visit it (remember the last visited node to know the right child is done).
 *
 * COMPLEXITY: Time O(n), Space O(h) (two-stack version O(n))
 *
 * Run: java Q009_PostorderTraversal.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_PostorderTraversal {
    static void rec(TreeNode n, List<Integer> out) { if (n == null) return; rec(n.left, out); rec(n.right, out); out.add(n.val); }

    static List<Integer> twoStacks(TreeNode root) {
        Deque<TreeNode> s1 = new ArrayDeque<>(), s2 = new ArrayDeque<>();
        if (root != null) s1.push(root);
        while (!s1.isEmpty()) {
            TreeNode n = s1.pop();
            s2.push(n);
            if (n.left != null) s1.push(n.left);
            if (n.right != null) s1.push(n.right);
        }
        List<Integer> out = new ArrayList<>();
        while (!s2.isEmpty()) out.add(s2.pop().val);
        return out;
    }

    static List<Integer> oneStack(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = root, last = null;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) { st.push(cur); cur = cur.left; }
            TreeNode top = st.peek();
            if (top.right != null && top.right != last) cur = top.right;
            else { out.add(top.val); last = st.pop(); }
        }
        return out;
    }

    public static void main(String[] args) {
        TreeNode t = tree(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9);
        List<Integer> r = new ArrayList<>();
        rec(t, r);
        check(r, List.of(4, 6, 7, 5, 2, 9, 8, 3, 1));
        check(twoStacks(t), r);
        check(oneStack(t), r);
        check(oneStack(tree(1, null, 2, 3)), List.of(3, 2, 1));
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
