# Contains Duplicate (217)

## Problem Information
- **Difficulty**: Easy
- **LeetCode URL**: https://leetcode.com/problems/contains-duplicate/
- **Topics**: Array, Hash Table, Sorting

## Problem Statement
Given an integer array `nums`, return `true` if any value appears **at least twice** in the array, and return `false` if every element is distinct.

## Input and Output
- **Input**: An integer array `nums`.
- **Output**: A boolean value – `true` if a duplicate exists, otherwise `false`.

## Examples
1. **Input**: `nums = [1,2,3,1]`\
   **Output**: `true`\
   **Explanation**: The element `1` occurs at indices `0` and `3`.
2. **Input**: `nums = [1,2,3,4]`\
   **Output**: `false`\
   **Explanation**: All elements are distinct.
3. **Input**: `nums = [1,1,1,3,3,4,3,2,4,2]`\
   **Output**: `true`

## Constraints
- `1 <= nums.length <= 10^5`
- `-10^9 <= nums[i] <= 10^9`

## Submitted Approach
The implementation uses a **brute‑force pairwise comparison**. It examines every possible pair of elements in the array. If any pair contains equal values, the method returns `true` immediately; otherwise, after all pairs have been checked, it returns `false`.

## Algorithm Explanation
1. Iterate index `i` from `0` to `nums.length‑1`.
2. For each `i`, iterate index `j` from `i+1` to `nums.length‑1`.
3. Compare `nums[i]` with `nums[j]`. If they are equal, a duplicate is found – return `true`.
4. If the nested loops finish without finding a duplicate, return `false`.

## Data Structures Used
No additional data structures are required. The algorithm works directly with the input array and uses primitive integer variables for loop counters.

## Complexity Analysis
- **Time Complexity**: `O(n^2)` – each element is compared with every later element.
- **Auxiliary Space Complexity**: `O(1)` – only a few integer variables are used regardless of input size.

## Java Code Explanation
- **Line 1**: Declares the `Solution` class required by LeetCode.
- **Line 2**: Defines the method `containsDuplicate` that receives the integer array.
- **Line 3**: Starts the outer loop (`i`) that selects the first element of a pair.
- **Line 4**: Starts the inner loop (`j`) that selects the second element, always positioned after `i` to avoid redundant checks.
- **Line 5**: Checks whether the two selected elements are equal.
- **Line 6**: If a duplicate is found, returns `true` immediately (early exit).
- **Line 10**: After all pairs have been examined without finding a duplicate, returns `false`.

## Dry Run
**Example**: `nums = [1, 2, 3, 1]`
- `i = 0` (value `1`)
  - `j = 1` (value `2`) → not equal.
  - `j = 2` (value `3`) → not equal.
  - `j = 3` (value `1`) → equal → `return true`.
The method stops here and outputs `true`.

## Expected Output
For the above example, the method returns `true` because a duplicate (`1`) exists.

## Important Observations and Edge Cases
- The algorithm returns as soon as the first duplicate is detected, which can reduce runtime for inputs where duplicates appear early.
- For an array of length `1`, the inner loop never runs, and the method correctly returns `false`.
- With the maximum allowed size (`10^5`), the quadratic time may lead to time‑limit exceeded on LeetCode; more efficient approaches (e.g., using a `HashSet`) are preferred for large inputs.

## Key Concepts Learned
- Nested loops for exhaustive pairwise comparison.
- Early exit strategy to improve average‑case performance.
- Constant auxiliary space usage.

## Java Solution File
`BruteForce.java`