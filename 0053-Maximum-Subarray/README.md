# Maximum Subarray (Problem 53)

## Problem Information
- **Difficulty**: Medium
- **LeetCode URL**: https://leetcode.com/problems/maximum-subarray/
- **Topics**: Array, Divide and Conquer, Dynamic Programming

## Problem Statement
Given an integer array `nums`, find the **contiguous subarray** (containing at least one number) which has the largest sum and return its sum.

## Input and Output
- **Input**: An integer array `nums` with length between 1 and 10⁵, each element in the range [-10⁴, 10⁴].
- **Output**: A single integer representing the maximum possible sum of a contiguous subarray.

## Examples
1. **Input**: `[-2,1,-3,4,-1,2,1,-5,4]`
   **Output**: `6`
   **Explanation**: The subarray `[4,-1,2,1]` yields the largest sum.
2. **Input**: `[1]`
   **Output**: `1`
   **Explanation**: The only subarray is the array itself.
3. **Input**: `[5,4,-1,7,8]`
   **Output**: `23`
   **Explanation**: The whole array forms the maximum‑sum subarray.

## Constraints
- `1 <= nums.length <= 10⁵`
- `-10⁴ <= nums[i] <= 10⁴`

## Kadane's Algorithm
The submitted solution uses **Kadane's Algorithm**, a classic dynamic‑programming / greedy technique that computes the maximum subarray sum in a single left‑to‑right pass.

## Algorithm Explanation
1. **Initialize** `currentSum` and `maxSum` with the first element of the array. These represent the best sum of a subarray ending at the current index and the best overall sum respectively.
2. **Iterate** from the second element to the end:
   - Update `currentSum` to the larger of:
     * Starting a new subarray at the current element (`nums[i]`).
     * Extending the previous subarray (`currentSum + nums[i]`).
   - Update `maxSum` to the larger of the existing `maxSum` and the new `currentSum`.
3. **Return** `maxSum` after the loop; it holds the maximum possible subarray sum.

## Data Structures Used
- Primitive integers: `currentSum`, `maxSum`, and the loop index `i`. No additional collections or arrays are allocated.

## Complexity Analysis
- **Time Complexity**: `O(n)` – each element is visited exactly once.
- **Auxiliary Space Complexity**: `O(1)` – only a constant number of integer variables are used regardless of input size.

## Java Code Explanation
- **Line 1‑2**: Define the `Solution` class required by LeetCode.
- **Line 3**: Method `maxSubArray` receives the input array.
- **Line 4‑5**: Initialise `currentSum` and `maxSum` with `nums[0]` to correctly handle negative‑only arrays.
- **Line 7‑9**: Loop from index `1` to `nums.length‑1`.
  - **Line 8**: `currentSum = Math.max(nums[i], currentSum + nums[i]);` decides whether to start a new subarray or extend the existing one.
  - **Line 9**: `maxSum = Math.max(maxSum, currentSum);` keeps track of the best sum seen so far.
- **Line 11**: Return the final `maxSum`.

## Dry Run (Example: `[-2,1,-3,4,-1,2,1,-5,4]`)
| i | nums[i] | currentSum (after update) | maxSum (after update) |
|---|---------|---------------------------|-----------------------|
| 0 | -2      | -2                        | -2                    |
| 1 | 1       | 1  (max of 1, -1)         | 1                     |
| 2 | -3      | -2 (max of -3, -2)        | 1                     |
| 3 | 4       | 4  (max of 4, 2)          | 4                     |
| 4 | -1      | 3  (max of -1, 3)         | 4                     |
| 5 | 2       | 5  (max of 2, 5)          | 5                     |
| 6 | 1       | 6  (max of 1, 6)          | 6                     |
| 7 | -5      | 1  (max of -5, 1)         | 6                     |
| 8 | 4       | 5  (max of 4, 5)          | 6                     |
The loop finishes with `maxSum = 6`.

## Expected Output
For the chosen example the algorithm returns `6`, which matches the expected maximum subarray sum.

## Important Observations and Edge Cases
- **All negative numbers**: Initialising with the first element ensures the algorithm returns the largest (least negative) value.
- **Single‑element array**: The loop body is skipped; the method returns that element.
- **Large input size**: Linear time and constant space satisfy the constraints up to 10⁵ elements.

## Key Concepts Learned
- Kadane's Algorithm
- Dynamic programming with constant‑space optimisation
- Greedy choice property for subarray problems
- Handling of edge cases (all negatives, single element)

## Java Solution File
`KadaneAlgorithm.java`
