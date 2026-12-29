# Majority Element (169)

## Problem Information
- **Difficulty**: Easy
- **LeetCode URL**: https://leetcode.com/problems/majority-element/
- **Topics**: Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm

## Problem Statement
Given an array `nums` of size `n`, return the **majority element**.

The majority element is the element that appears more than `⌊n / 2⌋` times. You may assume that the majority element always exists in the array.

## Input and Output
- **Input**: An integer array `nums` with `1 <= nums.length <= 5 * 10⁴` and each element in the range `[-10⁹, 10⁹]`.
- **Output**: A single integer representing the majority element.

## Examples
**Example 1**
```
Input: nums = [3,2,3]
Output: 3
Explanation: The element 3 appears 2 times, which is more than ⌊3/2⌋ = 1.
```

**Example 2**
```
Input: nums = [2,2,1,1,1,2,2]
Output: 2
Explanation: The element 2 appears 4 times, which is more than ⌊7/2⌋ = 3.
```

## Constraints
- `n == nums.length`
- `1 <= n <= 5 * 10⁴`
- `-10⁹ <= nums[i] <= 10⁹`
- The input is generated such that a majority element will exist in the array.

## Brute Force
The submitted solution follows a straightforward brute‑force strategy: for each element in the array it counts how many times that element occurs by scanning the entire array again. The first element whose count exceeds `n/2` is returned as the majority.

## Algorithm Explanation
1. Loop over each index `i` of the array (candidate element).
2. Initialise a counter `count` to 0.
3. Loop over each index `j` of the array and increment `count` whenever `nums[j]` equals `nums[i]`.
4. After the inner loop, if `count` is greater than `nums.length / 2`, return `nums[i]`.
5. If the loops finish without finding a majority (the problem guarantees this never happens), return `-1` as a safety fallback.

## Data Structures Used
- The original `int[] nums` array (input).
- Primitive `int` variables for loop indices (`i`, `j`) and the occurrence counter (`count`).
- No additional collections or auxiliary data structures are created.

## Complexity Analysis
- **Time Complexity**: `O(n²)` – The outer loop runs `n` times and for each iteration the inner loop also runs `n` times, resulting in `n * n` comparisons.
- **Auxiliary Space Complexity**: `O(1)` – Only a constant number of integer variables are used regardless of the input size.

## Java Code Explanation
- **Line 1‑2**: Declare the `Solution` class and the `majorityElement` method that receives the integer array.
- **Line 3**: Start the outer `for` loop selecting each element as a potential majority candidate.
- **Line 4**: Initialise `count` to zero for the current candidate.
- **Line 6‑9**: Inner `for` loop iterates through the whole array; each time an element equal to the candidate is found, `count` is incremented.
- **Line 11‑13**: After counting, check whether `count` exceeds half the array length. If true, return the candidate immediately.
- **Line 15‑16**: If the outer loop finishes without a return (theoretically impossible under the problem guarantee), return `-1` as a fallback.

## Dry Run
Using the official example `nums = [3, 2, 3]`:
1. `i = 0`, candidate = `3`. Inner loop counts two occurrences (`j = 0` and `j = 2`). Since `2 > 3/2 (1)`, the method returns `3`.
2. The algorithm stops here; no further iterations are needed.

## Expected Output
For the input `[3,2,3]` the method returns `3`, which is the element appearing more than `⌊3/2⌋ = 1` times.

## Important Observations and Edge Cases
- The algorithm works for the minimum size `n = 1`; the single element is immediately returned.
- Because the problem guarantees a majority element, the fallback `return -1;` is never executed for valid inputs.
- The worst‑case runtime is quadratic, which is acceptable for the given constraints but not optimal compared to linear‑time solutions (e.g., Boyer‑Moore voting).
- The solution uses constant extra memory, making it space‑efficient.

## Key Concepts Learned
- Brute‑force enumeration and counting.
- Nested loops and their impact on time complexity.
- Early return pattern when a condition is satisfied.
- Handling of guaranteed‑existence constraints.

## Java Solution File
`BruteForce.java`
