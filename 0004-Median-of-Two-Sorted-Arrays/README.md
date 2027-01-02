# Median of Two Sorted Arrays (Problem 4)

## Problem Information
- **Difficulty**: Hard
- **LeetCode URL**: https://leetcode.com/problems/median-of-two-sorted-arrays/
- **Topics**: Array, Binary Search, Divide and Conquer

## Problem Statement
Given two sorted arrays `nums1` and `nums2` of size `m` and `n` respectively, return **the median** of the two sorted arrays.

The overall run time complexity should be `O(log (m+n))`.

## Input and Output
- **Input**: Two integer arrays `nums1` and `nums2` (both may be empty, but `m + n >= 1`).
- **Output**: A `double` representing the median of the combined sorted elements.

## Examples
**Example 1**
```
Input: nums1 = [1,3], nums2 = [2]
Output: 2.00000
Explanation: Merged array = [1,2,3] and median is 2.
```

**Example 2**
```
Input: nums1 = [1,2], nums2 = [3,4]
Output: 2.50000
Explanation: Merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.
```

## Constraints
- `0 <= m <= 1000`
- `0 <= n <= 1000`
- `1 <= m + n <= 2000`
- `-10^6 <= nums1[i], nums2[i] <= 10^6`

## Sorting

### Algorithm Explanation
1. Compute the lengths `n` and `m` of the two input arrays.
2. Allocate a new integer array `result` of size `n + m`.
3. Copy every element of `nums1` into the first `n` positions of `result`.
4. Copy every element of `nums2` into `result` starting at index `n`.
5. Sort `result` using `Arrays.sort` (Java’s built‑in TimSort).
6. If the total length is even, the median is the average of the two middle values; otherwise it is the middle value.
7. Return the median as a `double`.

### Data Structures Used
- **`int[] result`** – a temporary array that holds all elements from both input arrays before sorting.

### Complexity Analysis
- **Time Complexity**: `O((m + n) log (m + n))`. Copying the arrays is linear, and the dominant operation is sorting the combined array.
- **Auxiliary Space Complexity**: `O(m + n)`. The extra array `result` stores all elements, and Java’s sorting algorithm may allocate additional temporary space proportional to the array size.

### Java Code Explanation
- **Import**: `java.util.Arrays` provides the `sort` method.
- **Method Signature**: `public double findMedianSortedArrays(int[] nums1, int[] nums2)` matches LeetCode’s required format.
- **Lines 5‑6**: Store the lengths of the input arrays.
- **Line 7**: Create the temporary array `result`.
- **Lines 9‑11**: First `for` loop copies `nums1` into `result`.
- **Lines 13‑15**: Second `for` loop copies `nums2` after the elements of `nums1`.
- **Line 17**: Sort the combined array.
- **Lines 18‑24**: Determine whether the total length is even or odd and compute the median accordingly. The division by `2.0` ensures a floating‑point result.
- **Line 26**: Return the computed median.

### Dry Run (Example 1)
Input: `nums1 = [1,3]`, `nums2 = [2]`
1. `n = 2`, `m = 1`, allocate `result[3]`.
2. After copying `nums1`: `result = [1, 3, 0]`.
3. After copying `nums2`: `result = [1, 3, 2]`.
4. Sort: `result = [1, 2, 3]`.
5. Length `len = 3` (odd) → median = `result[1] = 2`.
6. Return `2.0`.

### Expected Output
For the above example the method returns `2.0` because the merged sorted array is `[1,2,3]` and the middle element is `2`.

## Important Observations and Edge Cases
- The algorithm works even when one of the input arrays is empty; the non‑empty array is simply copied and sorted.
- Because the median is returned as a `double`, the division by `2.0` correctly produces a fractional result for even‑length inputs.
- The solution does **not** achieve the optimal `O(log (m+n))` time complexity required by the problem statement; it uses sorting, which is `O((m+n) log (m+n))`.
- Integer overflow is not a concern here because the sum of two `int` values is cast to `double` before division.

## Key Concepts Learned
- Merging two arrays into a single container.
- Using Java’s `Arrays.sort` (TimSort) for efficient sorting.
- Calculating median for both even and odd sized collections.
- Handling primitive arrays and basic loop constructs.

## Java Solution File
Sorting.java
