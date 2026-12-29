# Contains Duplicate (217)

## Problem Information
- **Difficulty:** Easy
- **LeetCode URL:** https://leetcode.com/problems/contains-duplicate/
- **Topics:** Array, Hash Table, Sorting

## Problem Statement
Given an integer array `nums`, return `true` if any value appears at least twice in the array, and return `false` if every element is distinct.

## Input and Output
- **Input:** An integer array `nums`.
- **Output:** A boolean value – `true` if a duplicate exists, otherwise `false`.

## Examples
**Example 1**
- Input: `nums = [1,2,3,1]`
- Output: `true`
- Explanation: The element `1` occurs at indices 0 and 3.

**Example 2**
- Input: `nums = [1,2,3,4]`
- Output: `false`
- Explanation: All elements are distinct.

**Example 3**
- Input: `nums = [1,1,1,3,3,4,3,2,4,2]`
- Output: `true`

## Constraints
- `1 <= nums.length <= 10^5`
- `-10^9 <= nums[i] <= 10^9`

## Submitted Approach
The solution uses a **HashSet** to keep track of numbers that have been seen while scanning the array once. If a number is already present in the set, a duplicate has been found and the method returns `true` immediately.

## Algorithm Explanation
1. Create an empty `HashSet<Integer>` called `seen`.
2. Iterate over each integer `num` in `nums`.
   - If `seen` already contains `num`, return `true`.
   - Otherwise, add `num` to `seen`.
3. If the loop finishes without finding a duplicate, return `false`.

## Data Structures Used
- `HashSet<Integer>` – provides O(1) average‑time membership checks and insertions.

## Complexity Analysis
- **Time Complexity:** O(n) – each element is processed once, and set operations are O(1) on average.
- **Auxiliary Space Complexity:** O(n) – in the worst case all elements are distinct and are stored in the set.

## Java Code Explanation
- **Line 1:** Imports `java.util.HashSet`.
- **Line 3:** Declares the `Solution` class required by LeetCode.
- **Line 4:** Defines the method `containsDuplicate` that receives the input array.
- **Line 5:** Instantiates an empty `HashSet<Integer>` named `seen`.
- **Line 7‑12:** For‑each loop over `nums`:
  - **Line 8:** Checks if `num` is already in `seen`. If yes, a duplicate exists → return `true`.
  - **Line 11:** Adds `num` to `seen` when it is not a duplicate.
- **Line 14:** After the loop, no duplicates were found → return `false`.

## Dry Run (Example 1: `[1,2,3,1]`)
1. `seen = {}`
2. Process `1`: not in `seen` → add → `seen = {1}`.
3. Process `2`: not in `seen` → add → `seen = {1,2}`.
4. Process `3`: not in `seen` → add → `seen = {1,2,3}`.
5. Process `1`: `seen.contains(1)` is `true` → method returns `true`.

## Expected Output
For the dry‑run example the method returns `true`, indicating that a duplicate value exists.

## Important Observations and Edge Cases
- The algorithm stops at the first duplicate, which can save time for large inputs with early repeats.
- Works correctly for negative numbers and the full integer range specified.
- If the array contains a single element, the loop finishes and the method returns `false` (no duplicate).
- The HashSet may grow up to `n` elements in the worst case, matching the space bound.

## Key Concepts Learned
- Using a hash‑based set for constant‑time membership testing.
- Early termination to improve average performance.
- Translating a simple logical condition into an efficient linear‑time algorithm.

## Java Solution File
`HashSet.java`