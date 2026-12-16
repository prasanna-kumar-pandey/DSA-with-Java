/*
 * Problem   : Binary Tree Traversals in Binary Tree
 * Sheets    : Striver A2Z #277 (Step 13.1: Traversals)
 * Practice  : https://takeuforward.org/binary-tree/binary-tree-traversal-inorder-preorder-postorder/
 *
 * QUESTION
 * Learn the traversal orders: depth-first (pre-order root-left-right, in-order left-root-right, post-order left-right-root) and breadth-first (level order).
 *
 * APPROACH
 * Recursive DFS differs only in where the node is visited relative to the two recursive calls. BFS uses a queue. For tree 1(2(4,5),3(6,7)): pre 1 2 4 5 3 6 7, in 4 2 5 1 6 3 7, post 4 5 2 6 7 3 1, level 1 2 3 4 5 6 7.
 *
 * COMPLEXITY: O(n) each
 *
 * Run: java Q003_TraversalTypes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_TraversalTypes {
    static void dfs(TreeNode n, List<Integer> pre, List<Integer> in, List<Integer> post) {
        if (n == null) return;
        pre.add(n.val);
        dfs(n.left, pre, in, post);
        in.add(n.val);
        dfs(n.right, pre, in, post);
        post.add(n.val);
    }

    static List<Integer> bfs(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Deque<TreeNode> q = new ArrayDeque<>();
        if (root != null) q.offer(root);
        while (!q.isEmpty()) {
            TreeNode n = q.poll();
            res.add(n.val);
            if (n.left != null) q.offer(n.left);
            if (n.right != null) q.offer(n.right);
        }
        return res;
    }

    public static void main(String[] args) {
        TreeNode t = tree(1, 2, 3, 4, 5, 6, 7);
        List<Integer> pre = new ArrayList<>(), in = new ArrayList<>(), post = new ArrayList<>();
        dfs(t, pre, in, post);
        check(pre, List.of(1, 2, 4, 5, 3, 6, 7));
        check(in, List.of(4, 2, 5, 1, 6, 3, 7));
        check(post, List.of(4, 5, 2, 6, 7, 3, 1));
        check(bfs(t), List.of(1, 2, 3, 4, 5, 6, 7));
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
