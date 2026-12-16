/*
 * Problem   : Check for Children Sum Property
 * Sheets    : Striver A2Z #302 (Step 13.3: Hard Problems)
 * Practice  : https://takeuforward.org/data-structure/check-for-children-sum-property-in-a-binary-tree/
 *
 * QUESTION
 * (a) Check whether every node's value equals the sum of its children's values (leaves are fine). (b) Make a tree satisfy the property by only increasing values.
 *
 * APPROACH
 * (a) Recursive check. (b) Going down, if the children's sum is less than the node, raise the children to the node's value; after returning, set node = sum of children (for non-leaves). This only increases values.
 *
 * COMPLEXITY: Time O(n), Space O(h)
 *
 * Run: java Q040_ChildrenSumProperty.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q040_ChildrenSumProperty {
    static boolean holds(TreeNode n) {
        if (n == null || (n.left == null && n.right == null)) return true;
        int s = (n.left == null ? 0 : n.left.val) + (n.right == null ? 0 : n.right.val);
        return s == n.val && holds(n.left) && holds(n.right);
    }

    static void make(TreeNode n) {
        if (n == null) return;
        int child = (n.left == null ? 0 : n.left.val) + (n.right == null ? 0 : n.right.val);
        if (child < n.val) {
            if (n.left != null) n.left.val = n.val;
            if (n.right != null) n.right.val = n.val;
        }
        make(n.left);
        make(n.right);
        int s = (n.left == null ? 0 : n.left.val) + (n.right == null ? 0 : n.right.val);
        if (n.left != null || n.right != null) n.val = s;
    }

    public static void main(String[] args) {
        check(holds(tree(10, 8, 2, 3, 5, 2)), true);
        check(holds(tree(1, 4, 3, 5)), false);
        TreeNode t = tree(50, 7, 2, 3, 5, 1, 30);
        make(t);
        check(holds(t), true);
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
