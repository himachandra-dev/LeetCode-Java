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

---

## Bit Manipulation

**Java File:** `BitManipulation.java`

### Approach Explanation

The solution uses the XOR (exclusive‑or) operation to cancel out all numbers that appear both as an index and as a value in the array. Because XOR of a number with itself is 0 and XOR with 0 leaves the number unchanged, the remaining value after processing the whole array is the missing number.

### Algorithm Steps

1. Initialise an integer result with the length of the array (which equals the upper bound n).
2. Iterate i from 0 to nums.length‑1.
3. For each i, update result with result XOR i XOR nums[i].
4. After the loop, result holds the missing number.
5. Return result.

### Data Structures Used

Only the input int[] array is accessed; no additional data structures are allocated. Two primitive int variables (result and the loop index i) are used.

### Complexity Analysis

- **Time Complexity:** O(n) – a single pass over the input array of length n.
- **Auxiliary Space Complexity:** O(1) – only a few primitive int variables are used regardless of input size.

### Java Code Explanation

1. `class Solution {` – declares the LeetCode solution class.
2. `public int missingNumber(int[] nums) {` – method signature receiving the integer array.
3. `int result = nums.length;` – starts result with n (the size of the array), which is the only possible missing value that is not an index.
4. (empty line) – improves readability.
5. `for (int i = 0; i < nums.length; i++) {` – loops over every index i of the array.
6. `result ^= i ^ nums[i];` – applies XOR between the current result, the index i, and the element at that index. This simultaneously cancels matching index/value pairs.
7. `}` – end of loop.
8. (empty line) – readability.
9. `return result;` – after all cancellations, result equals the missing number.
10. `}` – end of method.
11. `}` – end of class.

### Dry Run

Example: nums = [3,0,1] (n = 3)
Initial result = 3.
Iteration i=0: result = 3 ^ 0 ^ 3 = 0.
Iteration i=1: result = 0 ^ 1 ^ 0 = 1.
Iteration i=2: result = 1 ^ 2 ^ 1 = 2.
Loop ends, return result = 2, which is the missing number.

### Expected Output

For the example nums = [3,0,1] the algorithm returns 2, matching the expected missing number.

### Observations and Edge Cases

• The missing number can be n itself (e.g., when the array contains 0..n‑1). Initialising result with nums.length handles this case because n is never used as an index.
• XOR is associative and commutative, allowing the order of operations to be irrelevant.
• No extra memory is required, satisfying the O(1) space follow‑up requirement.
• Works for the full constraint range (n up to 10⁴) and with any permutation of the numbers.

### Key Concepts Learned

• XOR properties (a ^ a = 0, a ^ 0 = a, commutative, associative)
• Bit manipulation as a space‑efficient technique
• Linear traversal of arrays
• Constant‑space algorithm design
