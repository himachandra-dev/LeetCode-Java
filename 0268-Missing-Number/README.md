# Missing Number (268)

## Problem Information

- Difficulty: Easy
- LeetCode URL: https://leetcode.com/problems/missing-number/
- Topics: Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting

## Problem Statement

Given an array `nums` containing `n` distinct numbers in the range `[0, n]`, return the only number in the range that is missing from the array.

## Input and Output

- **Input:** An integer array `nums` of length `n` where each element is unique and satisfies `0 <= nums[i] <= n`.
- **Output:** An integer representing the missing number in the range `[0, n]`.

## Examples

**Example 1**
```
Input: nums = [3,0,1]
Output: 2
Explanation: n = 3, the numbers in the range are [0,1,2,3]. The number 2 does not appear in the array.
```

**Example 2**
```
Input: nums = [0,1]
Output: 2
Explanation: n = 2, the numbers in the range are [0,1,2]. The number 2 is missing.
```

**Example 3**
```
Input: nums = [9,6,4,2,3,5,7,0,1]
Output: 8
Explanation: n = 9, the numbers in the range are [0,1,2,3,4,5,6,7,8,9]. The number 8 is missing.
```

## Constraints

- `n == nums.length`
- `1 <= n <= 10^4`
- `0 <= nums[i] <= n`
- All numbers in `nums` are unique.

## Brute Force

The submitted solution checks every possible number from `0` to `n` and, for each candidate, scans the entire array to see if the candidate is present. The first candidate that is not found is returned as the missing number.

## Algorithm Explanation

1. Iterate `i` from `0` up to `nums.length` inclusive.
2. For each `i`, set a flag `found` to `false`.
3. Scan the whole `nums` array:
   - If an element equals `i`, set `found` to `true` and break the inner loop.
4. After the inner scan, if `found` is still `false`, `i` is the missing number; return it.
5. If the loop finishes without returning (theoretically impossible given the constraints), return `-1`.

## Data Structures Used

- The input array `int[] nums`.
- Primitive variables: `int i` for the outer loop index, `boolean found` as a flag, and `int num` for the inner loop element.

## Complexity Analysis

- **Time Complexity:** O(n²). The outer loop runs `n+1` times and the inner loop may traverse up to `n` elements each time, leading to at most `(n+1) * n` comparisons.
- **Auxiliary Space Complexity:** O(1). Only a few primitive variables are used regardless of input size.

## Java Code Explanation

- **Line 1‑2:** Class and method declaration.
- **Line 3:** Start of the outer `for` loop iterating `i` from `0` to `nums.length` inclusive.
- **Line 4:** Initialise `found` to `false` for the current candidate `i`.
- **Line 6‑10:** Enhanced `for` loop iterates over each `num` in `nums`. If `num` equals `i`, `found` becomes `true` and the loop breaks early.
- **Line 12‑14:** After scanning, if `found` remains `false`, the current `i` is not present in the array, so it is returned as the missing number.
- **Line 16:** If, for any unexpected reason, no missing number was found, `-1` is returned (this line is never reached for valid inputs).

## Dry Run (Example 1: nums = [3,0,1])

1. `i = 0` → inner loop finds `0` → `found = true` → continue.
2. `i = 1` → inner loop finds `1` → `found = true` → continue.
3. `i = 2` → inner loop checks `3`, `0`, `1`; none equal `2` → `found` stays `false` → return `2`.

The method returns `2`, matching the expected output.

## Expected Output

For the example `nums = [3,0,1]` the program outputs `2`.

## Important Observations and Edge Cases

- The algorithm relies on the guarantee that exactly one number in the range `[0, n]` is missing and that all other numbers are unique.
- The final `return -1;` is a safeguard; under the problem constraints it is never executed.
- For the maximum allowed `n = 10⁴`, the worst‑case number of comparisons is about 10⁸, which fits within typical time limits but is far from optimal.

## Key Concepts Learned

- Nested loops and brute‑force search.
- Array traversal using enhanced `for` loops.
- Early loop termination with `break`.
- Translating a mathematical definition (missing element in a range) into an exhaustive search.

## Java Solution File

`BruteForce.java`
