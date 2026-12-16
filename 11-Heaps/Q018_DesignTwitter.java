/*
 * Problem   : Design twitter
 * Sheets    : Striver A2Z #252 (Step 11.3: Hard Problems)
 * Practice  : https://leetcode.com/problems/design-twitter/
 *
 * QUESTION
 * Design a simplified Twitter: postTweet, follow, unfollow, and getNewsFeed(user) returning the 10 most recent tweet ids from the user and the people they follow.
 *
 * APPROACH
 * Each user keeps a list of (time, tweetId). For the feed, push the latest tweet of every relevant user into a max-heap by time and pop up to 10 times, pushing each popped tweet's predecessor from the same user (a k-way merge).
 *
 * COMPLEXITY: getNewsFeed O(f + 10 log f) for f followees; others O(1)
 *
 * Run: java Q018_DesignTwitter.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_DesignTwitter {
    static class Twitter {
        private int time = 0;
        private final Map<Integer, List<int[]>> tweets = new HashMap<>();
        private final Map<Integer, Set<Integer>> follows = new HashMap<>();
        void postTweet(int user, int id) { tweets.computeIfAbsent(user, u -> new ArrayList<>()).add(new int[]{time++, id}); }
        void follow(int a, int b) { if (a != b) follows.computeIfAbsent(a, u -> new HashSet<>()).add(b); }
        void unfollow(int a, int b) { follows.getOrDefault(a, new HashSet<>()).remove(b); }
        List<Integer> getNewsFeed(int user) {
            PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> y[0] - x[0]);           // {time, id, user, index}
            Set<Integer> people = new HashSet<>(follows.getOrDefault(user, Set.of()));
            people.add(user);
            for (int p : people) {
                List<int[]> t = tweets.get(p);
                if (t != null && !t.isEmpty()) { int i = t.size() - 1; pq.offer(new int[]{t.get(i)[0], t.get(i)[1], p, i}); }
            }
            List<Integer> feed = new ArrayList<>();
            while (!pq.isEmpty() && feed.size() < 10) {
                int[] top = pq.poll();
                feed.add(top[1]);
                if (top[3] > 0) { int[] prev = tweets.get(top[2]).get(top[3] - 1); pq.offer(new int[]{prev[0], prev[1], top[2], top[3] - 1}); }
            }
            return feed;
        }
    }

    public static void main(String[] args) {
        Twitter t = new Twitter();
        t.postTweet(1, 5);
        check(t.getNewsFeed(1), List.of(5));
        t.follow(1, 2);
        t.postTweet(2, 6);
        check(t.getNewsFeed(1), List.of(6, 5));
        t.unfollow(1, 2);
        check(t.getNewsFeed(1), List.of(5));
        for (int i = 0; i < 12; i++) t.postTweet(3, 100 + i);
        t.follow(1, 3);
        check(t.getNewsFeed(1).size(), 10);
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
