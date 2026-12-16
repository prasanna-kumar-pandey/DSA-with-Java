# 11. Heaps

_Priority queues, k-th element problems, merging and medians._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | Introduction to Priority Queues using Binary Heaps | Striver #241 · Striver #242 · Babbar #311 · Babbar #312 | [`Q001_HeapImplementation.java`](Q001_HeapImplementation.java) |
| 2 | Merge “K” sorted arrays. [ IMP ] | Babbar #316 | [`Q002_MergeKSortedArrays.java`](Q002_MergeKSortedArrays.java) |
| 3 | Check if an array represents a min-heap or not | Striver #243 | [`Q003_CheckMinHeapArray.java`](Q003_CheckMinHeapArray.java) |
| 4 | Merge 2 Binary Max Heaps | Babbar #317 | [`Q004_MergeTwoMaxHeaps.java`](Q004_MergeTwoMaxHeaps.java) |
| 5 | Convert min Heap to max Heap | Striver #244 · Babbar #326 | [`Q005_MinHeapToMaxHeap.java`](Q005_MinHeapToMaxHeap.java) |
| 6 | Kth largest sum continuous subarrays | Babbar #318 | [`Q006_KthLargestSubarraySum.java`](Q006_KthLargestSubarraySum.java) |
| 7 | Kth largest element in an array [use priority queue] | Striver #245 · Babbar #314 | [`Q007_KthLargestElement.java`](Q007_KthLargestElement.java) |
| 8 | Smallest range in “K” Lists | Babbar #321 | [`Q008_SmallestRangeKLists.java`](Q008_SmallestRangeKLists.java) |
| 9 | Kth smallest element in an array [use priority queue] | Striver #246 · Babbar #3 · Babbar #315 | [`Q009_KthSmallestElement.java`](Q009_KthSmallestElement.java) |
| 10 | Check if a Binary Tree is Heap | Babbar #323 | [`Q010_BinaryTreeIsHeap.java`](Q010_BinaryTreeIsHeap.java) |
| 11 | Sort K sorted array | Striver #247 | [`Q011_SortKSortedArray.java`](Q011_SortKSortedArray.java) |
| 12 | Convert BST to Min Heap | Babbar #325 | [`Q012_BstToMinHeap.java`](Q012_BstToMinHeap.java) |
| 13 | Merge M sorted Lists | Striver #248 · Babbar #156 · Babbar #320 | [`Q013_MergeKSortedLists.java`](Q013_MergeKSortedLists.java) |
| 14 | Minimum sum of two numbers formed from digits of an array | Babbar #328 | [`Q014_MinSumTwoNumbersDigits.java`](Q014_MinSumTwoNumbersDigits.java) |
| 15 | Replace each array element by its corresponding rank | Striver #249 | [`Q015_ReplaceByRank.java`](Q015_ReplaceByRank.java) |
| 16 | Task Scheduler | Striver #250 | [`Q016_TaskScheduler.java`](Q016_TaskScheduler.java) |
| 17 | Hands of Straights | Striver #251 | [`Q017_HandOfStraights.java`](Q017_HandOfStraights.java) |
| 18 | Design twitter | Striver #252 | [`Q018_DesignTwitter.java`](Q018_DesignTwitter.java) |
| 19 | Connect `n` ropes with minimal cost | Striver #253 · Babbar #250 · Babbar #324 | [`Q019_ConnectRopes.java`](Q019_ConnectRopes.java) |
| 20 | Kth largest element in a stream of running integers | Striver #254 | [`Q020_KthLargestStream.java`](Q020_KthLargestStream.java) |
| 21 | Maximum Sum Combination | Striver #255 | [`Q021_MaxSumCombination.java`](Q021_MaxSumCombination.java) |
| 22 | Find Median from Data Stream | Striver #256 · Babbar #322 | [`Q022_MedianFromDataStream.java`](Q022_MedianFromDataStream.java) |
| 23 | K most frequent elements | Striver #257 | [`Q023_TopKFrequent.java`](Q023_TopKFrequent.java) |

## 📘 Concepts

A **binary heap** is a complete binary tree stored in an array: children of index i are 2i+1 and 2i+2, the parent is (i−1)/2. In a min-heap every parent ≤ its children, so the minimum is at index 0.
- insert: add at the end and **sift up** — O(log n)
- remove min: move the last element to the root and **sift down** — O(log n)
- build a heap from an array: sift down from the last parent to the root — O(n)
Java: `PriorityQueue<Integer>` (min-heap), `new PriorityQueue<>(Collections.reverseOrder())` (max-heap), custom order with a comparator.
**k-th largest pattern:** keep a min-heap of size k — its top is the k-th largest (O(n log k)).

## 📝 Questions in detail

### 1. Introduction to Priority Queues using Binary Heaps  ·  Striver #241 · Striver #242 · Babbar #311 · Babbar #312

Implement a min-heap and a max-heap with an array (insert, peek, extract, heapify), and sort an array with heap sort.

**Approach:** One class parameterised by a comparator sign. siftUp swaps with the parent while the order is violated; siftDown swaps with the better child. Heap sort: build a max-heap in place (O(n)), then repeatedly swap the root with the last element and sift down within the shrinking prefix.

**Complexity:** insert/extract O(log n), build O(n), heap sort O(n log n) with O(1) extra space  ·  **Code:** [`Q001_HeapImplementation.java`](Q001_HeapImplementation.java)

### 2. Merge “K” sorted arrays. [ IMP ]  ·  Babbar #316

Merge k sorted arrays into one sorted array.

**Approach:** Min-heap of (value, array, index) holding the next element of every array; pop the smallest and push its successor.

**Complexity:** Time O(N log k) for N elements, Space O(k)  ·  **Code:** [`Q002_MergeKSortedArrays.java`](Q002_MergeKSortedArrays.java)

### 3. Check if an array represents a min-heap or not  ·  Striver #243

Check whether an array represents a min-heap.

**Approach:** Every parent index i < n/2 must satisfy a[i] ≤ a[2i+1] and a[i] ≤ a[2i+2] (when the child exists).

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q003_CheckMinHeapArray.java`](Q003_CheckMinHeapArray.java)

### 4. Merge 2 Binary Max Heaps  ·  Babbar #317

Merge two max-heaps (given as arrays) into one max-heap.

**Approach:** Concatenate the arrays and build a heap bottom-up: heapify every internal node from the last one to the root (O(n) total).

**Complexity:** Time O(n + m), Space O(n + m)  ·  **Code:** [`Q004_MergeTwoMaxHeaps.java`](Q004_MergeTwoMaxHeaps.java)

### 5. Convert min Heap to max Heap  ·  Striver #244 · Babbar #326

Convert an array that is a min-heap into a max-heap.

**Approach:** Ignore the existing order and build a max-heap bottom-up: sift down every parent from n/2 − 1 to 0. Building is O(n).

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q005_MinHeapToMaxHeap.java`](Q005_MinHeapToMaxHeap.java)

### 6. Kth largest sum continuous subarrays  ·  Babbar #318

Find the k-th largest sum among all contiguous subarrays.

**Approach:** Prefix sums give every subarray sum in O(1). Keep a min-heap of the k largest sums seen; its top is the answer.

**Complexity:** Time O(n² log k), Space O(k)  ·  **Code:** [`Q006_KthLargestSubarraySum.java`](Q006_KthLargestSubarraySum.java)

### 7. Kth largest element in an array [use priority queue]  ·  Striver #245 · Babbar #314

Return the k-th largest element of an array; also return the k largest elements (Love Babbar #314) in decreasing order.

**Approach:** Min-heap of size k: push each element and pop when the size exceeds k. The heap then holds the k largest; its top is the k-th largest. (Quickselect gives O(n) average.)

**Complexity:** Time O(n log k), Space O(k)  ·  **Code:** [`Q007_KthLargestElement.java`](Q007_KthLargestElement.java)

### 8. Smallest range in “K” Lists  ·  Babbar #321

Find the smallest range [a, b] that includes at least one number from each of k sorted lists (ties: smaller a).

**Approach:** Min-heap holding the current element of every list plus the current maximum. The range [heap min, max] covers all lists; improve it by advancing the list that holds the minimum, until some list runs out.

**Complexity:** Time O(N log k), Space O(k)  ·  **Code:** [`Q008_SmallestRangeKLists.java`](Q008_SmallestRangeKLists.java)

### 9. Kth smallest element in an array [use priority queue]  ·  Striver #246 · Babbar #3 · Babbar #315

Find the k-th smallest (and the k-th largest) element of an unsorted array.

**Approach:** Max-heap of size k for the k-th smallest (mirror of the previous problem). Quickselect: partition around a random pivot and recurse into only the side that contains index k − 1 — O(n) on average.

**Complexity:** Heap O(n log k); quickselect O(n) average  ·  **Code:** [`Q009_KthSmallestElement.java`](Q009_KthSmallestElement.java)

### 10. Check if a Binary Tree is Heap  ·  Babbar #323

Check whether a binary tree is a max-heap: a complete binary tree where every node is ≥ its children.

**Approach:** Completeness: number the nodes like an array (root 0, children 2i+1, 2i+2); the tree is complete iff every index < node count. Heap order: check each node against its children recursively.

**Complexity:** Time O(n), Space O(height)  ·  **Code:** [`Q010_BinaryTreeIsHeap.java`](Q010_BinaryTreeIsHeap.java)

### 11. Sort K sorted array  ·  Striver #247

Every element is at most k positions away from its place in the sorted order. Sort the array efficiently.

**Approach:** Min-heap of the next k + 1 elements: the smallest of them must be the next element of the sorted output.

**Complexity:** Time O(n log k), Space O(k)  ·  **Code:** [`Q011_SortKSortedArray.java`](Q011_SortKSortedArray.java)

### 12. Convert BST to Min Heap  ·  Babbar #325

Convert a complete BST into a min-heap with the extra condition that every value in a node's left subtree is smaller than every value in its right subtree.

**Approach:** Store the inorder (sorted) values, then overwrite the nodes in preorder with them: root gets the smallest, then the whole left subtree, then the right subtree — giving both heap order and left < right.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q012_BstToMinHeap.java`](Q012_BstToMinHeap.java)

### 13. Merge M sorted Lists  ·  Striver #248 · Babbar #156 · Babbar #320

Merge k sorted linked lists into one sorted list.

**Approach:** Put the head of every list into a min-heap ordered by value. Repeatedly take the smallest node, append it, and push its successor.

**Complexity:** Time O(N log k) for N nodes in total, Space O(k)  ·  **Code:** [`Q013_MergeKSortedLists.java`](Q013_MergeKSortedLists.java)

### 14. Minimum sum of two numbers formed from digits of an array  ·  Babbar #328

Form two numbers using all the given digits so that their sum is minimum.

**Approach:** Sort the digits and deal them alternately to the two numbers (smallest digits become the most significant ones).

**Complexity:** Time O(n log n), Space O(1)  ·  **Code:** [`Q014_MinSumTwoNumbersDigits.java`](Q014_MinSumTwoNumbersDigits.java)

### 15. Replace each array element by its corresponding rank  ·  Striver #249

Replace every element by its rank (1 = smallest; equal elements share a rank).

**Approach:** Sort a copy, give consecutive ranks to distinct values in a map, then map each element.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q015_ReplaceByRank.java`](Q015_ReplaceByRank.java)

### 16. Task Scheduler  ·  Striver #250

CPU tasks (letters) each take one unit; the same task needs a gap of n units between runs. Return the minimum total time.

**Approach:** Let maxF be the highest frequency and countMax how many tasks have it. The frame (maxF − 1) × (n + 1) + countMax is needed; if there are more tasks than that, no idle time is needed and the answer is the number of tasks.

**Complexity:** Time O(T), Space O(26)  ·  **Code:** [`Q016_TaskScheduler.java`](Q016_TaskScheduler.java)

### 17. Hands of Straights  ·  Striver #251

Can the cards be rearranged into groups of groupSize consecutive values?

**Approach:** Count cards in a TreeMap. Repeatedly take the smallest remaining card x; groups starting at x need x, x+1, …, x+size−1, each with at least count(x) copies; subtract.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q017_HandOfStraights.java`](Q017_HandOfStraights.java)

### 18. Design twitter  ·  Striver #252

Design a simplified Twitter: postTweet, follow, unfollow, and getNewsFeed(user) returning the 10 most recent tweet ids from the user and the people they follow.

**Approach:** Each user keeps a list of (time, tweetId). For the feed, push the latest tweet of every relevant user into a max-heap by time and pop up to 10 times, pushing each popped tweet's predecessor from the same user (a k-way merge).

**Complexity:** getNewsFeed O(f + 10 log f) for f followees; others O(1)  ·  **Code:** [`Q018_DesignTwitter.java`](Q018_DesignTwitter.java)

### 19. Connect `n` ropes with minimal cost  ·  Striver #253 · Babbar #250 · Babbar #324

Connecting two ropes of lengths a and b costs a + b. Connect all ropes into one with minimum total cost.

**Approach:** Greedy (Huffman-like): always connect the two shortest ropes, using a min-heap, and push the result back.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q019_ConnectRopes.java`](Q019_ConnectRopes.java)

### 20. Kth largest element in a stream of running integers  ·  Striver #254

Design a class that receives numbers one by one and returns the k-th largest number seen so far after each addition.

**Approach:** Keep a min-heap of the k largest numbers; add, pop if size > k, return the top.

**Complexity:** add O(log k), Space O(k)  ·  **Code:** [`Q020_KthLargestStream.java`](Q020_KthLargestStream.java)

### 21. Maximum Sum Combination  ·  Striver #255

Given arrays A and B of size n, return the k largest sums A[i] + B[j] over all pairs (i, j).

**Approach:** Sort both descending. The largest sum is A[0] + B[0]. Use a max-heap of (sum, i, j) with a visited set; after popping (i, j) push (i+1, j) and (i, j+1).

**Complexity:** Time O(n log n + k log k), Space O(k)  ·  **Code:** [`Q021_MaxSumCombination.java`](Q021_MaxSumCombination.java)

### 22. Find Median from Data Stream  ·  Striver #256 · Babbar #322

Design a structure that adds numbers from a stream and returns the current median at any time.

**Approach:** Two heaps: a max-heap for the smaller half and a min-heap for the larger half, balanced so the max-heap has the same size or one more. The median is the max-heap top or the average of both tops.

**Complexity:** add O(log n), median O(1)  ·  **Code:** [`Q022_MedianFromDataStream.java`](Q022_MedianFromDataStream.java)

### 23. K most frequent elements  ·  Striver #257

Return the k most frequent elements.

**Approach:** Count with a HashMap, then bucket sort: bucket[f] lists the elements with frequency f; read buckets from high to low until k elements are collected.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q023_TopKFrequent.java`](Q023_TopKFrequent.java)

---

[🏠 Home](../README.md)
