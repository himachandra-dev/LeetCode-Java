# Running Sum of 1d Array (1480)

## Problem Information
- Difficulty: Easy
- LeetCode URL: https://leetcode.com/problems/running-sum-of-1d-array/
- Topics: Array, Prefix Sum

## Problem Statement
Given an array `nums`. We define a running sum of an array as `runningSum[i] = sum(nums[0]…nums[i])`. Return the running sum of `nums`.

## Input and Output
- **Input:** An integer array `nums` of length *n* (1 ≤ *n* ≤ 1000).
- **Output:** An integer array of the same length where each element at index *i* is the sum of all elements from index 0 to *i* in the original array.

## Examples
**Example 1**
- Input: `nums = [1,2,3,4]`
- Output: `[1,3,6,10]`
- Explanation: Running sum is `[1, 1+2, 1+2+3, 1+2+3+4]`.

**Example 2**
- Input: `nums = [1,1,1,1,1]`
- Output: `[1,2,3,4,5]`
- Explanation: Running sum is `[1, 1+1, 1+1+1, 1+1+1+1, 1+1+1+1+1]`.

**Example 3**
- Input: `nums = [3,1,2,10,1]`
- Output: `[3,4,6,16,17]`

## Constraints
- 1 ≤ `nums.length` ≤ 1000
- -10⁶ ≤ `nums[i]` ≤ 10⁶

## Prefix Sum
The submitted solution uses the **Prefix Sum** technique, updating the input array in‑place to store the cumulative totals.

## Algorithm Explanation
1. Initialise a variable `sum` to 0.
2. Iterate over the array indices `i` from 0 to `nums.length‑1`.
   - Add the current element `nums[i]` to `sum`.
   - Store the new value of `sum` back into `nums[i]`.
3. After processing all elements, return the modified `nums` array, which now holds the running sums.

## Data Structures Used
- **int[] nums** – the input array, which is also used to store the output (in‑place modification).

## Complexity Analysis
- **Time Complexity:** O(n) – each element is visited exactly once.
- **Auxiliary Space Complexity:** O(1) – only a constant‑size integer variable `sum` is used; the input array itself is not counted as extra space.

## Java Code Explanation
- **Line 1‑2:** Class and method signatures required by LeetCode.
- **Line 3:** `int sum = 0;` – prepares a cumulative total.
- **Line 4‑7:** `for` loop iterates over every index. Inside the loop, `sum += nums[i];` updates the cumulative total, and `nums[i] = sum;` writes the running sum back into the array.
- **Line 8:** Returns the now‑filled array.

## Dry Run
Using the official example `nums = [1,2,3,4]`:
1. `sum = 0`
2. i=0 → `sum = 1`, `nums[0] = 1` → `[1,2,3,4]`
3. i=1 → `sum = 3`, `nums[1] = 3` → `[1,3,3,4]`
4. i=2 → `sum = 6`, `nums[2] = 6` → `[1,3,6,4]`
5. i=3 → `sum = 10`, `nums[3] = 10` → `[1,3,6,10]`
6. Return `[1,3,6,10]`.

## Expected Output
For the input `[1,2,3,4]` the method returns `[1,3,6,10]`. The same logic applies to the other official examples.

## Important Observations and Edge Cases
- Single‑element arrays are handled correctly (the element remains unchanged).
- Negative numbers are summed without special handling; the cumulative sum naturally reflects them.
- The algorithm modifies the original array; this is acceptable because the problem only requires the final array, not the original values.
- Given the constraints, integer overflow cannot occur (maximum possible sum is 1000 × 10⁶ = 10⁹, well within 32‑bit signed range).

## Key Concepts Learned
- Prefix‑sum (cumulative sum) technique
- In‑place array manipulation
- Simple iterative loops in Java
- Basic time and space complexity reasoning

## Java Solution File
PrefixSum.java
