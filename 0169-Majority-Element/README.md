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

---

## Boyer–Moore Majority Vote

**Java File:** `BoyerMoore.java`

### Approach Explanation

The solution implements the Boyer–Moore Majority Vote algorithm, a greedy linear‑time method that maintains a candidate element and a counter. When the counter drops to zero, the current element becomes the new candidate. Because a majority element (> n/2 occurrences) is guaranteed, the final candidate is the answer.

### Algorithm Steps

1. Set `candidate` to 0 and `count` to 0.
2. Iterate over each number `num` in the array.
   a. If `count` is 0, assign `candidate = num`.
   b. If `num` equals `candidate`, increment `count`; otherwise decrement `count`.
3. After the loop, return `candidate` as the majority element.

### Data Structures Used

Only primitive `int` variables (`candidate` and `count`) are used; no additional collections or arrays are allocated.

### Complexity Analysis

- **Time Complexity:** O(n) – the array is traversed exactly once.
- **Auxiliary Space Complexity:** O(1) – only two integer variables are used regardless of input size.

### Java Code Explanation

1: `int candidate = 0;` – initializes the variable that will hold the potential majority element.
2: `int count = 0;` – initializes the counter that tracks the balance between the candidate and other numbers.
4-11: `for (int num : nums) { ... }` – iterates through every element of the input array.
5-7: `if (count == 0) { candidate = num; }` – when the current balance is zero, the algorithm adopts the current number as the new candidate.
9-11: `if (num == candidate) { count++; } else { count--; }` – increases the balance if the current number matches the candidate; otherwise, decreases it.
13: `return candidate;` – after processing all elements, the candidate is guaranteed to be the majority element per problem constraints.

### Dry Run

Example array: [3, 2, 3]
- Start: candidate=0, count=0
- First num=3: count==0 → candidate=3; num==candidate → count=1
- Second num=2: num!=candidate → count=0
- Third num=3: count==0 → candidate=3; num==candidate → count=1
Loop ends, return candidate=3.

### Expected Output

3 – the element 3 appears more than ⌊3/2⌋ = 1 time, satisfying the majority condition.

### Observations and Edge Cases

• The algorithm relies on the guarantee that a majority element exists; otherwise, the final candidate might not be valid.
• Initialization of `candidate` to 0 is safe because it is overwritten before any comparison when `count` is 0.
• Works for negative numbers and the full integer range because only equality checks are performed.
• No extra memory is allocated, making it suitable for large inputs within the given constraints.

### Key Concepts Learned

Boyer–Moore Majority Vote, greedy counting, linear scan, constant extra space, majority element property.
