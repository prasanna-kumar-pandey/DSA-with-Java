# 14. Binary Search Trees

_BST operations, validation, construction and problems._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | Introduction to Binary Search Tree | Striver #313 | [`Q001_BstIntroduction.java`](Q001_BstIntroduction.java) |
| 2 | Populate Inorder successor of all nodes | Babbar #202 | [`Q002_PopulateInorderSuccessor.java`](Q002_PopulateInorderSuccessor.java) |
| 3 | Search in a Binary Search Tree | Striver #314 · Babbar #197 | [`Q003_SearchBst.java`](Q003_SearchBst.java) |
| 4 | Convert Binary tree into BST | Babbar #205 | [`Q004_BinaryTreeToBst.java`](Q004_BinaryTreeToBst.java) |
| 5 | Find Min/Max in BST | Striver #315 · Babbar #199 | [`Q005_MinMaxBst.java`](Q005_MinMaxBst.java) |
| 6 | Convert a normal BST into a Balanced BST | Babbar #206 | [`Q006_BalanceBst.java`](Q006_BalanceBst.java) |
| 7 | Ceil in a Binary Search Tree | Striver #316 | [`Q007_CeilBst.java`](Q007_CeilBst.java) |
| 8 | Find the median of BST in O(n) time and O(1) space | Babbar #211 | [`Q008_MedianBstMorris.java`](Q008_MedianBstMorris.java) |
| 9 | Floor in a Binary Search Tree | Striver #317 | [`Q009_FloorBst.java`](Q009_FloorBst.java) |
| 10 | Count BST nodes that lie in a given range | Babbar #212 | [`Q010_CountBstNodesInRange.java`](Q010_CountBstNodesInRange.java) |
| 11 | Insert a given Node in Binary Search Tree | Striver #318 | [`Q011_InsertBst.java`](Q011_InsertBst.java) |
| 12 | Replace every element with the least greater element on its right | Babbar #213 | [`Q012_ReplaceLeastGreaterRight.java`](Q012_ReplaceLeastGreaterRight.java) |
| 13 | Delete a Node in Binary Search Tree | Striver #319 · Babbar #198 | [`Q013_DeleteBst.java`](Q013_DeleteBst.java) |
| 14 | Given "n" appointments, find the conflicting appointments | Babbar #214 | [`Q014_ConflictingAppointments.java`](Q014_ConflictingAppointments.java) |
| 15 | Find K-th smallest/largest element in BST | Striver #320 · Babbar #208 · Babbar #209 | [`Q015_KthSmallestLargestBst.java`](Q015_KthSmallestLargestBst.java) |
| 16 | Check preorder is valid or not | Babbar #215 | [`Q016_ValidPreorderBst.java`](Q016_ValidPreorderBst.java) |
| 17 | Check if a tree is a BST or BT | Striver #321 · Babbar #201 | [`Q017_ValidateBst.java`](Q017_ValidateBst.java) |
| 18 | Check whether BST contains Dead end | Babbar #216 | [`Q018_BstDeadEnd.java`](Q018_BstDeadEnd.java) |
| 19 | LCA in Binary Search Tree | Striver #322 · Babbar #203 | [`Q019_LcaBst.java`](Q019_LcaBst.java) |
| 20 | Flatten BST to sorted list | Babbar #218 | [`Q020_FlattenBstSortedList.java`](Q020_FlattenBstSortedList.java) |
| 21 | Construct a BST from a preorder traversal | Striver #323 · Babbar #204 | [`Q021_BstFromPreorder.java`](Q021_BstFromPreorder.java) |
| 22 | Inorder Successor/Predecessor in BST | Striver #324 · Babbar #200 | [`Q022_SuccessorPredecessorBst.java`](Q022_SuccessorPredecessorBst.java) |
| 23 | Merge 2 BST's | Striver #325 · Babbar #207 | [`Q023_MergeTwoBsts.java`](Q023_MergeTwoBsts.java) |
| 24 | Two Sum In BST | Check if there exists a pair with Sum K | Striver #326 · Babbar #210 | [`Q024_TwoSumBst.java`](Q024_TwoSumBst.java) |
| 25 | Recover BST | Correct BST with two nodes swapped | Striver #327 | [`Q025_RecoverBst.java`](Q025_RecoverBst.java) |
| 26 | Largest BST in Binary Tree | Striver #328 · Babbar #217 | [`Q026_LargestBstInTree.java`](Q026_LargestBstInTree.java) |

## 📘 Concepts

A **binary search tree** keeps every value of the left subtree smaller than the node and every value of the right subtree larger. Consequences:
- Search, insert, delete, floor and ceil take O(h): O(log n) when balanced, O(n) when skewed (balanced trees such as red-black trees — Java's `TreeMap` — guarantee O(log n)).
- **In-order traversal of a BST is sorted** — the key to k-th smallest, validation, recovery, merging and two-sum problems.
- Pass down an allowed range (low, high) to validate or construct a BST.

## 📝 Questions in detail

### 1. Introduction to Binary Search Tree  ·  Striver #313

Introduction to binary search trees: build one by inserting values and observe that the in-order traversal is sorted and that the height depends on the insertion order.

**Approach:** Insert by walking left for smaller values and right for larger ones. Inserting sorted data produces a skewed tree of height n.

**Complexity:** Insert O(h)  ·  **Code:** [`Q001_BstIntroduction.java`](Q001_BstIntroduction.java)

### 2. Populate Inorder successor of all nodes  ·  Babbar #202

Every node has an extra `next` pointer. Set it to the node's inorder successor (null for the last node).

**Approach:** Reverse inorder traversal (right, node, left) remembering the previously visited node — that node is the current node's successor.

**Complexity:** Time O(n), Space O(height)  ·  **Code:** [`Q002_PopulateInorderSuccessor.java`](Q002_PopulateInorderSuccessor.java)

### 3. Search in a Binary Search Tree  ·  Striver #314 · Babbar #197

Find the node with value val in a BST (return its subtree, or null).

**Approach:** Walk from the root: go left if val is smaller, right if larger.

**Complexity:** Time O(h), Space O(1)  ·  **Code:** [`Q003_SearchBst.java`](Q003_SearchBst.java)

### 4. Convert Binary tree into BST  ·  Babbar #205

Convert a binary tree to a BST without changing its shape (only the values move).

**Approach:** Collect the values (inorder), sort them, then write them back with another inorder traversal — the inorder of a BST is sorted.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q004_BinaryTreeToBst.java`](Q004_BinaryTreeToBst.java)

### 5. Find Min/Max in BST  ·  Striver #315 · Babbar #199

Find the minimum and maximum values in a BST.

**Approach:** The minimum is the leftmost node, the maximum the rightmost node.

**Complexity:** Time O(h), Space O(1)  ·  **Code:** [`Q005_MinMaxBst.java`](Q005_MinMaxBst.java)

### 6. Convert a normal BST into a Balanced BST  ·  Babbar #206

Convert an unbalanced BST into a balanced BST with the same values.

**Approach:** Inorder gives the sorted values; build a balanced tree by taking the middle as the root and recursing on both halves.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q006_BalanceBst.java`](Q006_BalanceBst.java)

### 7. Ceil in a Binary Search Tree  ·  Striver #316

Find the ceil of x in a BST: the smallest value ≥ x (-1 if none).

**Approach:** Walk down: if node ≥ x, record it and go left looking for something smaller but still ≥ x; else go right.

**Complexity:** Time O(h), Space O(1)  ·  **Code:** [`Q007_CeilBst.java`](Q007_CeilBst.java)

### 8. Find the median of BST in O(n) time and O(1) space  ·  Babbar #211

Find the median of a BST in O(n) time and O(1) extra space.

**Approach:** Morris inorder traversal (threads instead of a stack). First pass counts the nodes; second pass stops at the middle position(s) of the inorder sequence; average the two middles for an even count.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q008_MedianBstMorris.java`](Q008_MedianBstMorris.java)

### 9. Floor in a Binary Search Tree  ·  Striver #317

Find the floor of x in a BST: the largest value ≤ x (-1 if none).

**Approach:** If node ≤ x, record it and go right; else go left.

**Complexity:** Time O(h), Space O(1)  ·  **Code:** [`Q009_FloorBst.java`](Q009_FloorBst.java)

### 10. Count BST nodes that lie in a given range  ·  Babbar #212

Count the BST nodes whose values lie in [l, h].

**Approach:** Recurse, pruning: if the node is below l only the right subtree can contain answers; if above h only the left one.

**Complexity:** Time O(height + answer), Space O(height)  ·  **Code:** [`Q010_CountBstNodesInRange.java`](Q010_CountBstNodesInRange.java)

### 11. Insert a given Node in Binary Search Tree  ·  Striver #318

Insert a value into a BST (it is not present yet) and return the root.

**Approach:** Iteratively walk to the null position where the value belongs and attach a new node.

**Complexity:** Time O(h), Space O(1)  ·  **Code:** [`Q011_InsertBst.java`](Q011_InsertBst.java)

### 12. Replace every element with the least greater element on its right  ·  Babbar #213

Replace every element by the least element greater than it on its right side (-1 if none).

**Approach:** Scan from the right inserting values into a BST (here a TreeSet, a self-balancing BST); before inserting a[i], its inorder successor among the inserted values is `higher(a[i])`.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q012_ReplaceLeastGreaterRight.java`](Q012_ReplaceLeastGreaterRight.java)

### 13. Delete a Node in Binary Search Tree  ·  Striver #319 · Babbar #198

Delete the node with a given key from a BST.

**Approach:** Find the node. No left child → replace it by its right child (and vice versa). Two children → copy the in-order successor's value (minimum of the right subtree) into it and delete that successor from the right subtree.

**Complexity:** Time O(h), Space O(h)  ·  **Code:** [`Q013_DeleteBst.java`](Q013_DeleteBst.java)

### 14. Given "n" appointments, find the conflicting appointments  ·  Babbar #214

Appointments [start, end) arrive in order. Print every appointment that conflicts with some earlier appointment.

**Approach:** Interval tree: a BST keyed by start where each node also stores the maximum end in its subtree. Overlap search: if the left subtree's max end > new start, an overlap may be on the left — go left; else go right. Then insert the appointment.

**Complexity:** Time O(n log n) for a balanced tree (O(n²) worst for this simple BST), Space O(n)  ·  **Code:** [`Q014_ConflictingAppointments.java`](Q014_ConflictingAppointments.java)

### 15. Find K-th smallest/largest element in BST  ·  Striver #320 · Babbar #208 · Babbar #209

Find the k-th smallest and the k-th largest values in a BST.

**Approach:** In-order traversal counts nodes in increasing order; stop at the k-th. For the k-th largest do a reverse in-order (right, node, left). Iterative with a stack so we can stop early.

**Complexity:** Time O(h + k), Space O(h)  ·  **Code:** [`Q015_KthSmallestLargestBst.java`](Q015_KthSmallestLargestBst.java)

### 16. Check preorder is valid or not  ·  Babbar #215

Check whether an array can be the preorder traversal of a BST.

**Approach:** Stack + lower bound: when a larger value arrives, pop all smaller values — the last popped becomes the lower bound (we are now in its right subtree). Any later value below the bound is invalid.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q016_ValidPreorderBst.java`](Q016_ValidPreorderBst.java)

### 17. Check if a tree is a BST or BT  ·  Striver #321 · Babbar #201

Check whether a binary tree is a valid BST (strictly increasing in-order).

**Approach:** Pass an allowed open range (low, high) down the tree: left children narrow the high bound, right children narrow the low bound. Use long bounds so Integer.MIN/MAX values work.

**Complexity:** Time O(n), Space O(h)  ·  **Code:** [`Q017_ValidateBst.java`](Q017_ValidateBst.java)

### 18. Check whether BST contains Dead end  ·  Babbar #216

A BST holds positive integers. A dead end is a leaf after which no new value can be inserted. Does the BST contain a dead end?

**Approach:** Pass the open range (min, max) of allowed values down the tree (start [1, ∞)). A leaf is a dead end when its allowed range contains only its own value: min == max.

**Complexity:** Time O(n), Space O(height)  ·  **Code:** [`Q018_BstDeadEnd.java`](Q018_BstDeadEnd.java)

### 19. LCA in Binary Search Tree  ·  Striver #322 · Babbar #203

Find the lowest common ancestor of two values in a BST.

**Approach:** Walk from the root: if both values are smaller go left, if both larger go right; otherwise the current node splits them and is the LCA.

**Complexity:** Time O(h), Space O(1)  ·  **Code:** [`Q019_LcaBst.java`](Q019_LcaBst.java)

### 20. Flatten BST to sorted list  ·  Babbar #218

Flatten a BST into a sorted "list": every node's left is null and right points to the next larger node.

**Approach:** Inorder traversal relinking: keep the previously visited node, set prev.right = cur and cur.left = null.

**Complexity:** Time O(n), Space O(height)  ·  **Code:** [`Q020_FlattenBstSortedList.java`](Q020_FlattenBstSortedList.java)

### 21. Construct a BST from a preorder traversal  ·  Striver #323 · Babbar #204

Construct a BST from its pre-order traversal.

**Approach:** Recursive with an upper bound: take the next pre-order value if it is below the bound, build its left subtree with bound = value and its right subtree with the parent's bound. Each value is consumed once.

**Complexity:** Time O(n), Space O(h)  ·  **Code:** [`Q021_BstFromPreorder.java`](Q021_BstFromPreorder.java)

### 22. Inorder Successor/Predecessor in BST  ·  Striver #324 · Babbar #200

Find the in-order successor (smallest value greater than key) and predecessor (largest value smaller than key) in a BST.

**Approach:** Successor: walk down; when the node is greater than key record it and go left, else go right. Predecessor: mirror.

**Complexity:** Time O(h), Space O(1)  ·  **Code:** [`Q022_SuccessorPredecessorBst.java`](Q022_SuccessorPredecessorBst.java)

### 23. Merge 2 BST's  ·  Striver #325 · Babbar #207

Return all values of two BSTs in sorted order (the BST-iterator problem is the building block).

**Approach:** A BST iterator holds a stack of the left spine; next() pops a node and pushes the left spine of its right child — amortised O(1), O(h) space. Run two iterators and merge like two sorted lists.

**Complexity:** Time O(n + m), Space O(h1 + h2)  ·  **Code:** [`Q023_MergeTwoBsts.java`](Q023_MergeTwoBsts.java)

### 24. Two Sum In BST | Check if there exists a pair with Sum K  ·  Striver #326 · Babbar #210

(a) Is there a pair of nodes in one BST summing to k? (b) Love Babbar: count pairs (one node from each of two BSTs) whose sum is x.

**Approach:** (a) Two BST iterators — ascending from the left and descending from the right — act as two pointers on the sorted values, O(h) space. (b) Ascending iterator on tree 1 and descending iterator on tree 2; move like two pointers.

**Complexity:** Time O(n), Space O(h)  ·  **Code:** [`Q024_TwoSumBst.java`](Q024_TwoSumBst.java)

### 25. Recover BST | Correct BST with two nodes swapped  ·  Striver #327

Exactly two nodes of a BST were swapped by mistake. Fix the tree without changing its structure.

**Approach:** In-order traversal finds "drops" where prev > current. The first wrong node is prev at the first drop; the second is current at the last drop (adjacent swap gives only one drop). Swap their values.

**Complexity:** Time O(n), Space O(h) (O(1) with Morris)  ·  **Code:** [`Q025_RecoverBst.java`](Q025_RecoverBst.java)

### 26. Largest BST in Binary Tree  ·  Striver #328 · Babbar #217

Return the size of the largest subtree of a binary tree that is a BST.

**Approach:** Post-order returning (min, max, size) for each subtree. A node forms a BST if left.max < node < right.min; then size = left + right + 1 and the range widens. Otherwise return an impossible range (min = −∞, max = +∞) so no ancestor can be a BST, carrying the best size up.

**Complexity:** Time O(n), Space O(h)  ·  **Code:** [`Q026_LargestBstInTree.java`](Q026_LargestBstInTree.java)

---

[🏠 Home](../README.md)
