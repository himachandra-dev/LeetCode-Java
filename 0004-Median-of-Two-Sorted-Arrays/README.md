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

---

## Binary Search Partition

**Java File:** `BinarySearch.java`

### Approach Explanation

The solution uses a binary‑search based partitioning technique. By always binary‑searching the shorter array, it finds a split point where the left side of both arrays contains exactly half of the total elements and all elements on the left are less than or equal to those on the right. The median is then derived from the border elements of the partitions.

### Algorithm Steps

1. If nums1 is longer than nums2, swap them so that nums1 is the shorter array.
2. Initialise low = 0 and high = length of nums1. Compute half = (n + m + 1) / 2, where n and m are the lengths of nums1 and nums2.
3. While low <= high: 
   a. i = (low + high) / 2 (partition index for nums1).
   b. j = half - i (partition index for nums2).
   c. left1 = (i == 0) ? -∞ : nums1[i‑1]; right1 = (i == n) ? +∞ : nums1[i];
   d. left2 = (j == 0) ? -∞ : nums2[j‑1]; right2 = (j == m) ? +∞ : nums2[j];
   e. If left1 <= right2 && left2 <= right1, correct partition found: 
        i. If total length is odd, median = max(left1, left2).
        ii. Else median = (max(left1, left2) + min(right1, right2)) / 2.
   f. Else if left1 > right2, move high = i‑1 (need smaller i).
   g. Else, move low = i+1 (need larger i).
4. Return the computed median.

### Data Structures Used

Primitive int[] arrays for the two sorted inputs. Integer sentinel values (Integer.MIN_VALUE and Integer.MAX_VALUE) are used to represent -∞ and +∞ when a partition touches the array boundaries.

### Complexity Analysis

- **Time Complexity:** O(log(min(m, n))) – the algorithm performs a binary search on the smaller of the two input arrays, halving the search space each iteration.
- **Auxiliary Space Complexity:** O(1) auxiliary – only a constant number of primitive variables are used; the input arrays themselves are not counted.

### Java Code Explanation

1: class Solution { – declares the LeetCode solution class.
2: public double findMedianSortedArrays(int[] nums1, int[] nums2) { – method signature returning the median as double.
3-4: if (nums1.length > nums2.length){ return findMedianSortedArrays(nums2,nums1); } – ensures nums1 is the shorter array by swapping arguments recursively.
5: int n = nums1.length; – length of the shorter array.
6: int m = nums2.length; – length of the longer array.
7: int low = 0; – lower bound of binary search on nums1.
8: int high = n; – upper bound (inclusive).
9: int half = (n + m + 1)/2; – number of elements that must appear in the left partitions combined.
10: while (low <= high){ – binary‑search loop.
11: int i = (low + high)/2; – candidate partition index in nums1.
12: int j = half - i; – corresponding partition index in nums2.
13: int left1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1]; – max element on the left side of nums1 partition or -∞.
14: int right1 = (i == n) ? Integer.MAX_VALUE : nums1[i]; – min element on the right side of nums1 partition or +∞.
15: int left2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1]; – analogous for nums2 left side.
16: int right2 = (j == m) ? Integer.MAX_VALUE : nums2[j]; – analogous for nums2 right side.
17-22: if ((left1 <= right2) && (left2 <= right1)) { … } – checks whether the current partition is valid. If valid, computes median: odd total → max(left1,left2); even total → average of max(left side) and min(right side).
23-25: else if (left1 > right2){ high = i - 1; } – left side of nums1 is too large, move partition left.
26-28: else{ low = i + 1; } – left side of nums1 is too small, move partition right.
29: } – end of while loop.
30: return 0.0; – fallback (theoretically unreachable because a valid partition always exists).
31: } – end of method.
32: } – end of class.

### Dry Run

Example: nums1 = [1,3] (n=2), nums2 = [2] (m=1). Since nums1 is longer, the method swaps the arrays, so now nums1 = [2] (n=1), nums2 = [1,3] (m=2).
half = (1+2+1)/2 = 2.
Iteration 1: low=0, high=1 → i=(0+1)/2=0, j=2-0=2.
left1 = Integer.MIN_VALUE, right1 = nums1[0]=2.
left2 = nums2[1]=3 (since j=2, j-1=1), right2 = Integer.MAX_VALUE (j==m).
Check: left1 <= right2 (true) and left2 <= right1 (3 <= 2) false.
Since left2 > right1, else branch executes → low = i+1 = 1.
Iteration 2: low=1, high=1 → i=1, j=2-1=1.
left1 = nums1[0]=2, right1 = Integer.MAX_VALUE.
left2 = nums2[0]=1, right2 = nums2[1]=3.
Now left1 <= right2 (2 <= 3) true and left2 <= right1 (1 <= INF) true → valid partition.
Total length = 3 (odd) → median = max(left1,left2) = max(2,1) = 2.0.
The method returns 2.0, which matches the expected median.

### Expected Output

2.0

### Observations and Edge Cases

• The algorithm works even when one array is empty because the sentinel values handle the missing side.
• Swapping ensures the binary search runs on the smaller array, guaranteeing O(log(min(m,n))) time.
• Using Integer.MIN_VALUE / Integer.MAX_VALUE as -∞ and +∞ works because input values are bounded by ±10⁶, far from the sentinel extremes.
• The final return 0.0 is unreachable; a valid partition always exists due to the problem constraints.

### Key Concepts Learned

Binary search, partitioning technique for median, handling edge boundaries with sentinel values, O(log n) search on sorted arrays, careful management of odd/even total length.
