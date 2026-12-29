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
The solution iterates through the array while storing each encountered number in a `HashSet`. If a number is already present in the set, a duplicate has been found and the method returns `true` immediately. If the loop finishes without finding a duplicate, the method returns `false`.

## Algorithm Explanation
1. Create an empty `HashSet<Integer>` called `seen`.
2. For each integer `num` in `nums`:
   a. If `seen` already contains `num`, return `true`.
   b. Otherwise, add `num` to `seen`.
3. After processing all elements, return `false`.

## Data Structures Used
- `HashSet<Integer>` – provides average‑case O(1) time for `contains` and `add` operations.

## Complexity Analysis
- **Time Complexity:** O(n), where n is the length of `nums`, because each element is processed once.
- **Auxiliary Space Complexity:** O(n) in the worst case when all elements are unique and are stored in the set.

## Java Code Explanation
- **Line 1:** Imports `java.util.HashSet` to use the hash‑set data structure.
- **Line 3:** Declares the class `Solution` as required by LeetCode.
- **Line 4:** Defines the method `containsDuplicate` that receives the integer array.
- **Line 5:** Instantiates an empty `HashSet<Integer>` named `seen`.
- **Line 7‑11:** Enhanced for‑loop iterates over each `num` in `nums`.
   - **Line 8:** Checks if `num` is already in `seen`. If yes, a duplicate exists → return `true`.
   - **Line 10:** Adds `num` to `seen` when it is not a duplicate.
- **Line 13:** If the loop completes without returning, all numbers are distinct → return `false`.

## Dry Run (Example: `[1,2,3,1]`)
1. `seen` = {}.
2. Process `1`: not in `seen` → add → `seen` = {1}.
3. Process `2`: not in `seen` → add → `seen` = {1,2}.
4. Process `3`: not in `seen` → add → `seen` = {1,2,3}.
5. Process `1`: `seen` contains `1` → return `true`.

## Expected Output
For the example above the method returns `true` because the value `1` appears more than once.

## Important Observations and Edge Cases
- The array length is guaranteed to be at least 1, so the method never deals with an empty input.
- A single‑element array will always return `false` because no duplicate can exist.
- The algorithm works with negative numbers and the full integer range because `HashSet` stores objects, not primitive constraints.
- Early termination on the first duplicate keeps the average runtime lower for inputs that contain duplicates early.

## Key Concepts Learned
- Using a hash‑based set for constant‑time membership checks.
- Early exit strategy to improve average performance.
- Understanding trade‑off between time (O(n)) and extra space (O(n)).

## Java Solution File
`HashSet.java`

---

## Approach: Sort the array and then scan for adjacent equal elements.

**Java file:** `Sorting.java`

### Explanation
The solution sorts the input array in‑place and then checks each pair of consecutive elements for equality. If any pair matches, a duplicate exists; otherwise the array contains all distinct values.

### Complexity Analysis
- **Time Complexity:** O(n log n)
- **Space Complexity:** O(1) additional (in‑place)

### Key Concepts
In‑place array sorting, linear traversal, duplicate detection, time‑space trade‑off.

---

## Approach 1: Iterate through the array while storing each encountered value in a TreeSet. The TreeSet.add() method returns false when the element is already present, which indicates a duplicate. Return true immediately when a duplicate is found; otherwise return false after processing all elements.

**Java file:** `TreeSet.java`

### Explanation
The solution uses a TreeSet (a self‑balancing binary search tree) to keep track of numbers that have already been seen. Adding an element to a TreeSet takes O(log n) time; therefore scanning the whole array costs O(n log n). The set stores at most n distinct elements, giving O(n) auxiliary space.

### Complexity Analysis
- **Time Complexity:** O(n log n)
- **Space Complexity:** O(n)

### Key Concepts
Set data structure, TreeSet implementation, add() return value semantics, early exit pattern, time‑space trade‑off between TreeSet (O(log n)) and HashSet (O(1) average).
