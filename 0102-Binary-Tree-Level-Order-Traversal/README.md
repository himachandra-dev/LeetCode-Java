# Binary Tree Level Order Traversal (102)

## Problem Information
- Difficulty: Medium
- LeetCode URL: https://leetcode.com/problems/binary-tree-level-order-traversal/
- Topics: Tree, Breadth-First Search, Binary Tree

## Problem Statement
Given the `root` of a binary tree, return the level order traversal of its nodes' values (i.e., from left to right, level by level).

## Input and Output
- **Input**: `TreeNode root` – the root node of a binary tree (may be `null`).
- **Output**: `List<List<Integer>>` – a list where each inner list contains the node values of one tree level, ordered from top to bottom and from left to right within each level.

## Examples

**Example 1**
```
Input: root = [3,9,20,null,null,15,7]
Output: [[3],[9,20],[15,7]]
```
Explanation: The first level contains `3`. The second level contains `9` and `20`. The third level contains `15` and `7`.

**Example 2**
```
Input: root = [1]
Output: [[1]]
```
Explanation: Single node tree yields one level.

**Example 3**
```
Input: root = []
Output: []
```
Explanation: Empty tree returns an empty list.

## Constraints
- The number of nodes is in the range `[0, 2000]`.
- `-1000 <= Node.val <= 1000`.

## Breadth-First Search (BFS)

### Algorithm Explanation
1. If `root` is `null`, return an empty result list.
2. Initialise a `Queue<TreeNode>` and enqueue the `root`.
3. While the queue is not empty, process one tree level at a time:
   a. Record the current queue size (`size`) – this equals the number of nodes on the current level.
   b. Create an empty `List<Integer>` called `level` to store values of this level.
   c. Loop `size` times:
      - Dequeue a node, add its `val` to `level`.
      - If the node has a left child, enqueue it.
      - If the node has a right child, enqueue it.
   d. After the loop, add `level` to the final `result` list.
4. Return `result` after all levels have been processed.

### Data Structures Used
- **Queue<TreeNode>** (implemented with `LinkedList`): Holds nodes to be visited in FIFO order, enabling level‑by‑level processing.
- **List<List<Integer>> result**: Stores the final collection of levels.
- **List<Integer> level**: Temporary list for node values of the current depth.

### Complexity Analysis
- **Time Complexity**: `O(N)` – each of the `N` nodes is visited exactly once.
- **Auxiliary Space Complexity**: `O(W)` where `W` is the maximum width of the tree (the largest number of nodes stored in the queue at any one time). The output list itself uses `O(N)` space but is not counted as auxiliary.

### Java Code Explanation
- **Line 1‑2**: Method signature returning a list of integer lists.
- **Line 3‑4**: Initialise the `result` container.
- **Line 6‑8**: Early return for an empty tree.
- **Line 10‑11**: Create the queue and enqueue the root node.
- **Line 13‑22**: Main `while` loop that continues until the queue is empty.
   - **Line 14**: Capture the number of nodes at the current level.
   - **Line 15**: Initialise the `level` list for this depth.
   - **Line 17‑21**: `for` loop iterating exactly `size` times, dequeuing nodes, recording values, and enqueuing children.
   - **Line 23**: Append the completed `level` list to `result`.
- **Line 26**: Return the populated `result`.

### Dry Run (Example 1)
Tree: `[3,9,20,null,null,15,7]`
1. Queue starts with `[3]`.
2. First iteration (`size=1`): dequeue `3`, `level=[3]`, enqueue `9` and `20`. Result becomes `[[3]]`.
3. Second iteration (`size=2`): dequeue `9` (`level=[9]`), no children; dequeue `20` (`level=[9,20]`), enqueue `15` and `7`. Result becomes `[[3],[9,20]]`.
4. Third iteration (`size=2`): dequeue `15` (`level=[15]`), no children; dequeue `7` (`level=[15,7]`), no children. Result becomes `[[3],[9,20],[15,7]]`. Queue is empty, loop ends.

### Expected Output
For the above example the method returns `[[3],[9,20],[15,7]]`.

### Important Observations and Edge Cases
- An empty input (`root == null`) yields an empty list.
- Children are enqueued in left‑then‑right order, guaranteeing left‑to‑right ordering within each level.
- The algorithm works for any binary tree shape, including highly unbalanced trees.

### Key Concepts Learned
- Breadth‑First Search (BFS) on trees.
- Use of a FIFO queue to manage level traversal.
- Collecting results per level using temporary lists.
- Handling null roots gracefully.

## Java Solution File
BreadthFirstSearch.java
