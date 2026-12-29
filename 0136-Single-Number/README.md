# Single Number (136)

## Problem Information
- **Difficulty**: Easy
- **LeetCode URL**: https://leetcode.com/problems/single-number/
- **Topics**: Array, Bit Manipulation

## Problem Statement
Given a non‑empty array of integers `nums`, every element appears **twice** except for one element that appears **once**. Find and return that single element. The solution must run in linear time and use only constant extra space.

## Input and Output
- **Input**: An integer array `nums` with length `1 <= nums.length <= 3·10⁴`. Each value satisfies `-3·10⁴ <= nums[i] <= 3·10⁴`.
- **Output**: The integer value that occurs exactly once in the array.

## Examples
1. **Input**: `nums = [2,2,1]`  
   **Output**: `1`
2. **Input**: `nums = [4,1,2,1,2]`  
   **Output**: `4`
3. **Input**: `nums = [1]`  
   **Output**: `1`

Each example demonstrates that all numbers except one appear twice, and the method returns the unique number.

## Constraints
- `1 <= nums.length <= 3 * 10⁴`
- `-3 * 10⁴ <= nums[i] <= 3 * 10⁴`
- Exactly one element appears once; all others appear twice.

## Brute Force
The submitted solution follows a straightforward brute‑force approach: for every element it counts how many times that element occurs in the whole array. The element whose count is `1` is the answer.

## Algorithm Explanation
1. Loop over each index `i` of the array.
2. Initialise a counter `count` to `0` for the current element `nums[i]`.
3. Loop over each index `j` of the array and increment `count` whenever `nums[i] == nums[j]`.
4. After the inner loop, if `count` equals `1`, return `nums[i]` immediately.
5. If the outer loop finishes without finding such an element (theoretically impossible given the constraints), return `-1` as a fallback.

## Data Structures Used
- The input integer array `nums`.
- Primitive `int` variables for loop indices (`i`, `j`) and the occurrence counter (`count`).
- No additional collections or auxiliary data structures are employed.

## Complexity Analysis
- **Time Complexity**: `O(n²)` – The outer loop runs `n` times and for each iteration the inner loop also runs `n` times, resulting in quadratic time.
- **Auxiliary Space Complexity**: `O(1)` – Only a few integer variables are used regardless of input size.

## Java Code Explanation
- `class Solution {` – LeetCode expects a class named `Solution`.
- `public int singleNumber(int[] nums) {` – Method signature returning the unique integer.
- `for (int i = 0; i < nums.length; i++) {` – Outer loop iterating over each element.
- `int count = 0;` – Reset counter for the current element.
- `for (int j = 0; j < nums.length; j++) {` – Inner loop to compare the current element with every other element.
- `if (nums[i] == nums[j]) { count++; }` – Increment counter when a match is found.
- `if (count == 1) { return nums[i]; }` – If the element appears exactly once, return it.
- `return -1;` – Fallback return; unreachable for valid inputs.
- Closing braces complete the method and class.

## Dry Run
**Input**: `[2, 2, 1]`
1. `i = 0` (`nums[0] = 2`): inner loop counts two occurrences → `count = 2` → not returned.
2. `i = 1` (`nums[1] = 2`): same result → `count = 2`.
3. `i = 2` (`nums[2] = 1`): inner loop finds only one match → `count = 1` → returns `1`.
The method correctly outputs `1`.

## Expected Output
For the example `[2,2,1]` the algorithm returns `1`, which is the element that appears only once.

## Important Observations and Edge Cases
- The algorithm relies on the problem guarantee that exactly one element is unique; otherwise it would return `-1`.
- Works with negative numbers because equality comparison is value‑based.
- Performance degrades for large `n` due to the quadratic loop, but it satisfies the problem’s correctness requirements.

## Key Concepts Learned
- Brute‑force search using nested loops.
- Counting occurrences in an array without extra storage.
- Understanding trade‑offs between simplicity and efficiency.

## Java Solution File
`BruteForce.java`
