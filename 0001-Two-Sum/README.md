# Two Sum (Problem 1)

## Problem Information
- **Difficulty:** Easy
- **LeetCode URL:** https://leetcode.com/problems/two-sum/
- **Topics:** Array, Hash Table

## Problem Statement
You are given an array of integers `nums` and an integer `target`. Return the indices of the two numbers such that they add up to `target`. Each input has exactly one solution, and you may not use the same element twice. The answer can be returned in any order.

## Input and Output
- **Input:** An integer array `nums` and an integer `target`.
- **Output:** An integer array of length 2 containing the two indices.

## Examples
**Example 1**
- Input: `nums = [2,7,11,15]`, `target = 9`
- Output: `[0,1]`
- Explanation: `nums[0] + nums[1] = 2 + 7 = 9`.

**Example 2**
- Input: `nums = [3,2,4]`, `target = 6`
- Output: `[1,2]`
- Explanation: `nums[1] + nums[2] = 2 + 4 = 6`.

**Example 3**
- Input: `nums = [3,3]`, `target = 6`
- Output: `[0,1]`
- Explanation: `nums[0] + nums[1] = 3 + 3 = 6`.

## Constraints
- `2 <= nums.length <= 10^4`
- `-10^9 <= nums[i] <= 10^9`
- `-10^9 <= target <= 10^9`
- Exactly one valid answer exists.

## Brute Force

### Algorithm Explanation
1. Iterate over each element `i` in the array.
2. For each `i`, compute the required complement `req = target - nums[i]`.
3. Scan the remaining elements `j` (where `j > i`) to find a value equal to `req`.
4. As soon as a matching pair is found, return the indices `[i, j]`.
5. If no pair is found after all iterations, return an empty array (the problem guarantees this will not happen).

### Data Structures Used
- The input array `nums` (provided by the caller).
- Primitive integer variables for loop counters and the complement calculation.
- A newly created integer array of size 2 for the result.

### Complexity Analysis
- **Time Complexity:** O(n²) – For each of the `n` elements we may scan up to `n‑1` remaining elements.
- **Auxiliary Space Complexity:** O(1) – Only a few integer variables and the constant‑size result array are allocated; no additional data structures grow with input size.

### Java Code Explanation
- **Line 1:** Define the class `Solution`.
- **Line 2:** Declare the method `twoSum` that receives `int[] nums` and `int target` and returns `int[]`.
- **Line 3‑4:** Outer `for` loop iterates index `i` from `0` to `nums.length‑1`.
- **Line 5:** Compute the needed complement `req` for the current element.
- **Line 6‑9:** Inner `for` loop iterates index `j` from `i+1` to the end of the array, checking if `nums[j]` equals `req`. If a match is found, a new array containing `{i, j}` is returned immediately.
- **Line 10:** After both loops, return an empty array (theoretically unreachable because a solution is guaranteed).

### Dry Run (Example 1)
- Input: `nums = [2,7,11,15]`, `target = 9`.
- Outer loop `i = 0`: `req = 9 - 2 = 7`.
- Inner loop checks `j = 1` → `nums[1] = 7` equals `req`. The method returns `[0,1]`.

### Expected Output
For the above example the method returns the array `[0,1]`.

### Important Observations and Edge Cases
- The problem guarantees exactly one solution, so the method will always return inside the nested loops.
- If the guarantee were removed, the final `return new int[]{}` would indicate no pair found.
- The algorithm does not modify the input array.
- Because it uses a double loop, it may be slow for the maximum input size (`10⁴` elements), but it satisfies the problem requirements.

### Key Concepts Learned
- Nested iteration (brute‑force search).
- Complement calculation for pair‑sum problems.
- Early return pattern.
- Constant auxiliary space usage.

## Java Solution File
BruteForce.java
