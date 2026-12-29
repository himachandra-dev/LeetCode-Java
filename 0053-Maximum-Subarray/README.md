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

---

## Brute Force

**Java file:** `BruteForce.java`

### Explanation
The solution checks every possible contiguous subarray by using two nested loops, accumulates the sum for each subarray, and keeps the maximum sum found.

### Algorithm Explanation
1. Initialise maxSum to Integer.MIN_VALUE.
2. For each start index i from 0 to n-1, set currentSum to 0.
3. For each end index j from i to n-1, add nums[j] to currentSum and update maxSum with Math.max(maxSum, currentSum).
4. After all i and j have been processed, return maxSum.

### Data Structures Used
Only primitive int variables (maxSum, currentSum, loop indices) and the input int[] array are used; no additional collections.

### Complexity Analysis
- **Time Complexity:** O(n^2)
- **Space Complexity:** O(1)

### Java Code Explanation
Line 1: class Solution { – defines the solution class required by LeetCode.
Line 2: public int maxSubArray(int[] nums) { – method signature returning the maximum subarray sum.
Line 3: int maxSum = Integer.MIN_VALUE; – initializes the global maximum to the smallest possible int so any real sum will replace it.
Line 5: for (int i = 0; i < nums.length; i++) { – outer loop selects the start index of a subarray.
Line 6: int currentSum = 0; – resets the running sum for the new start index.
Line 8: for (int j = i; j < nums.length; j++) { – inner loop extends the subarray to the right.
Line 9: currentSum += nums[j]; – adds the current element to the running sum.
Line 10: maxSum = Math.max(maxSum, currentSum); – updates the best sum found so far.
Line 13: } – closes inner loop.
Line 14: } – closes outer loop.
Line 16: return maxSum; – returns the maximum subarray sum after all possibilities have been examined.
Line 17: } – closes the method.
Line 18: } – closes the class.

### Dry Run
Example input: [-2,1,-3,4,-1,2,1,-5,4]
- i=0: currentSum progresses -2, -1, -4, 0, -1, 1, 2, -3, 1; maxSum becomes 2.
- i=1: currentSum progresses 1, -2, 2, 1, 3, 4, -1, 3; maxSum becomes 4.
- i=2: currentSum progresses -3, 1, 0, 2, 1, -4, 0; maxSum stays 4.
- i=3: currentSum progresses 4, 3, 5, 6, 1, 5; maxSum becomes 6.
- i=4..8: no sum exceeds 6.
Final returned value: 6.

### Expected Output
6

### Important Observations and Edge Cases
• Works for arrays containing all negative numbers because maxSum starts at Integer.MIN_VALUE.
• Handles single‑element arrays correctly.
• Time complexity O(n^2) makes it impractical for the upper constraint (n = 10^5); a linear‑time algorithm (Kadane) is preferred for large inputs.
• No risk of integer overflow within given constraints, but the use of Integer.MIN_VALUE guards against edge cases.

### Key Concepts
Nested loops, brute‑force enumeration, running sum accumulation, Math.max, handling of extreme negative values, constant auxiliary space.
