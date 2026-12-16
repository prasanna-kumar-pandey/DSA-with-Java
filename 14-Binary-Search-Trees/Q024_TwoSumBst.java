/*
 * Problem   : Two Sum In BST | Check if there exists a pair with Sum K
 * Sheets    : Striver A2Z #326 (Step 14.2: Practice Problems) · Love Babbar 450 #210 (Binary Search Trees)
 * Practice  : https://leetcode.com/problems/two-sum-iv-input-is-a-bst/
 *
 * QUESTION
 * (a) Is there a pair of nodes in one BST summing to k? (b) Love Babbar: count pairs (one node from each of two BSTs) whose sum is x.
 *
 * APPROACH
 * (a) Two BST iterators — ascending from the left and descending from the right — act as two pointers on the sorted values, O(h) space. (b) Ascending iterator on tree 1 and descending iterator on tree 2; move like two pointers.
 *
 * COMPLEXITY: Time O(n), Space O(h)
 *
 * Run: java Q024_TwoSumBst.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_TwoSumBst {
    static class It {
        private final Deque<TreeNode> st = new ArrayDeque<>();
        private final boolean asc;
        It(TreeNode root, boolean asc) { this.asc = asc; push(root); }
        private void push(TreeNode n) { for (; n != null; n = asc ? n.left : n.right) st.push(n); }
        boolean has() { return !st.isEmpty(); }
        int peek() { return st.peek().val; }
        void advance() { TreeNode n = st.pop(); push(asc ? n.right : n.left); }
    }

    static boolean findTarget(TreeNode root, int k) {
        It l = new It(root, true), r = new It(root, false);
        while (l.has() && r.has() && l.peek() < r.peek()) {
            int s = l.peek() + r.peek();
            if (s == k) return true;
            if (s < k) l.advance(); else r.advance();
        }
        return false;
    }

    static int countPairs(TreeNode a, TreeNode b, int x) {
        It l = new It(a, true), r = new It(b, false);
        int count = 0;
        while (l.has() && r.has()) {
            int s = l.peek() + r.peek();
            if (s == x) { count++; l.advance(); r.advance(); }
            else if (s < x) l.advance(); else r.advance();
        }
        return count;
    }

    public static void main(String[] args) {
        check(findTarget(tree(5, 3, 6, 2, 4, null, 7), 9), true);
        check(findTarget(tree(5, 3, 6, 2, 4, null, 7), 28), false);
        check(countPairs(tree(5, 3, 7, 2, 4, 6, 8), tree(10, 6, 15, 3, 8, 11, 18), 16), 3);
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
