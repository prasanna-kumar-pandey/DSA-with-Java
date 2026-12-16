/*
 * Problem   : Delete a node in DLL
 * Sheets    : Striver A2Z #130 (Step 6.2: Learn Doubly LinkedList)
 * Practice  : https://takeuforward.org/data-structure/delete-last-node-of-a-doubly-linked-list/
 *
 * QUESTION
 * Delete from a doubly linked list: the head, the tail, the k-th node, and a given node.
 *
 * APPROACH
 * To delete node x: x.prev.next = x.next and x.next.prev = x.prev, taking care when x is the head or the tail.
 *
 * COMPLEXITY: Given node O(1); k-th O(n); Space O(1)
 *
 * Run: java Q015_DeleteNodeDLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_DeleteNodeDLL {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static Node deleteNode(Node head, Node x) {
        if (x.prev != null) x.prev.next = x.next; else head = x.next;
        if (x.next != null) x.next.prev = x.prev;
        x.prev = x.next = null;
        return head;
    }

    static Node deleteK(Node head, int k) {
        Node cur = head;
        for (int i = 1; i < k && cur != null; i++) cur = cur.next;
        return cur == null ? head : deleteNode(head, cur);
    }

    static Node deleteHead(Node head) { return head == null ? null : deleteNode(head, head); }
    static Node deleteTail(Node head) { if (head == null) return null; Node t = head; while (t.next != null) t = t.next; return deleteNode(head, t); }

    static Node build(int... a) { Node h = null, t = null; for (int x : a) { Node n = new Node(x); if (h == null) h = n; else { t.next = n; n.prev = t; } t = n; } return h; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) { if (h.next != null && h.next.prev != h) throw new AssertionError(); l.add(h.val); } return l; }

    public static void main(String[] args) {
        check(toList(deleteHead(build(1, 2, 3))), List.of(2, 3));
        check(toList(deleteTail(build(1, 2, 3))), List.of(1, 2));
        check(toList(deleteK(build(1, 2, 3, 4), 2)), List.of(1, 3, 4));
        Node h = build(5, 6, 7);
        check(toList(deleteNode(h, h.next.next)), List.of(5, 6));
        check(toList(deleteHead(build(9))), List.of());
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
