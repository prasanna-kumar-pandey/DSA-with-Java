/*
 * Problem   : Merge 2 BST's
 * Sheets    : Striver A2Z #325 (Step 14.2: Practice Problems) · Love Babbar 450 #207 (Binary Search Trees)
 * Practice  : https://leetcode.com/problems/binary-search-tree-iterator/
 *
 * QUESTION
 * Return all values of two BSTs in sorted order (the BST-iterator problem is the building block).
 *
 * APPROACH
 * A BST iterator holds a stack of the left spine; next() pops a node and pushes the left spine of its right child — amortised O(1), O(h) space. Run two iterators and merge like two sorted lists.
 *
 * COMPLEXITY: Time O(n + m), Space O(h1 + h2)
 *
 * Run: java Q023_MergeTwoBsts.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_MergeTwoBsts {
    static class BSTIterator {
        private final Deque<TreeNode> st = new ArrayDeque<>();
        BSTIterator(TreeNode root) { push(root); }
        private void push(TreeNode n) { for (; n != null; n = n.left) st.push(n); }
        boolean hasNext() { return !st.isEmpty(); }
        int peek() { return st.peek().val; }
        int next() { TreeNode n = st.pop(); push(n.right); return n.val; }
    }

    static List<Integer> merge(TreeNode a, TreeNode b) {
        BSTIterator x = new BSTIterator(a), y = new BSTIterator(b);
        List<Integer> res = new ArrayList<>();
        while (x.hasNext() || y.hasNext()) {
            if (!y.hasNext() || (x.hasNext() && x.peek() <= y.peek())) res.add(x.next());
            else res.add(y.next());
        }
        return res;
    }

    public static void main(String[] args) {
        check(merge(tree(5, 3, 6, 2, 4), tree(2, 1, 3, null, null, null, 7, 6)), List.of(1, 2, 2, 3, 3, 4, 5, 6, 6, 7));
        BSTIterator it = new BSTIterator(tree(7, 3, 15, null, null, 9, 20));
        check(it.next() + "," + it.next() + "," + it.hasNext(), "3,7,true");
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
