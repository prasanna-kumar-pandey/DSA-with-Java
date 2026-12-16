/*
 * Problem   : Check if a Binary Tree is Heap
 * Sheets    : Love Babbar 450 #323 (Heap)
 *
 * QUESTION
 * Check whether a binary tree is a max-heap: a complete binary tree where every node is ≥ its children.
 *
 * APPROACH
 * Completeness: number the nodes like an array (root 0, children 2i+1, 2i+2); the tree is complete iff every index < node count. Heap order: check each node against its children recursively.
 *
 * COMPLEXITY: Time O(n), Space O(height)
 *
 * Run: java Q010_BinaryTreeIsHeap.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_BinaryTreeIsHeap {
    static int count(TreeNode n) { return n == null ? 0 : 1 + count(n.left) + count(n.right); }

    static boolean complete(TreeNode n, int idx, int total) {
        if (n == null) return true;
        if (idx >= total) return false;
        return complete(n.left, 2 * idx + 1, total) && complete(n.right, 2 * idx + 2, total);
    }

    static boolean heapOrder(TreeNode n) {
        if (n == null) return true;
        if (n.left != null && n.left.val > n.val) return false;
        if (n.right != null && n.right.val > n.val) return false;
        return heapOrder(n.left) && heapOrder(n.right);
    }

    static boolean isHeap(TreeNode root) { return complete(root, 0, count(root)) && heapOrder(root); }

    public static void main(String[] args) {
        check(isHeap(tree(97, 46, 37, 12, 3, 7, 31, 6, 9)), true);
        check(isHeap(tree(97, 46, 37, 12, 3, 7, 31, null, 2, 4)), false);   // not complete
        check(isHeap(tree(5, 2, 3, 1, 8)), false);                          // 8 > 2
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
