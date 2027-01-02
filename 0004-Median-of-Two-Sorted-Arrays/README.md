# Median of Two Sorted Arrays (Problem 4)

## Problem Information

- **Difficulty:** Hard
- **LeetCode:** [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/)
- **Topics:** Array, Binary Search, Divide and Conquer

## Problem Statement

Given two sorted arrays `nums1` and `nums2`, return the median of the two sorted arrays.

The overall runtime complexity should be **O(log(m + n))**.

## Input and Output

- **Input:** Two integer arrays `nums1` and `nums2`.
- **Output:** A `double` representing the median of all combined elements.

## Examples

**Example 1**

```text
Input:
nums1 = [1,3]
nums2 = [2]

Output:
2.00000

Explanation:
Merged array = [1,2,3]
Median = 2
```

**Example 2**

```text
Input:
nums1 = [1,2]
nums2 = [3,4]

Output:
2.50000

Explanation:
Merged array = [1,2,3,4]
Median = (2 + 3) / 2 = 2.5
```

## Constraints

- `0 <= nums1.length <= 1000`
- `0 <= nums2.length <= 1000`
- `1 <= nums1.length + nums2.length <= 2000`
- `-10⁶ <= nums1[i], nums2[i] <= 10⁶`

---

# Approach 1: Sorting

**Java Solution File:** `Sorting.java`

## 1. Approach Explanation

This approach combines both input arrays into a single array and sorts the resulting array.

After sorting, the median is calculated based on whether the total number of elements is odd or even.

## 2. Algorithm Steps

1. Calculate the lengths of both input arrays.
2. Create a new array of size `n + m`.
3. Copy all elements from `nums1` into the new array.
4. Copy all elements from `nums2` into the remaining positions.
5. Sort the combined array using `Arrays.sort()`.
6. Calculate the total number of elements.
7. If the total length is odd, return the middle element.
8. If the total length is even, return the average of the two middle elements.

## 3. Data Structures Used

- **int[] result:** Temporary array that stores all elements from both input arrays.
- **Arrays.sort():** Java utility method used to sort the combined array.

## 4. Complexity Analysis

- **Time Complexity:** O((m + n) log(m + n))
  - Copying both arrays takes O(m + n).
  - Sorting the combined array takes O((m + n) log(m + n)).

- **Auxiliary Space Complexity:** O(m + n)
  - The temporary array stores all elements.
  - Sorting may also require additional implementation-dependent space.

## 5. Java Code Explanation

- **Import:** `java.util.Arrays` provides the sorting method.
- **Method Signature:** Defines the required LeetCode method returning a `double`.
- **Array Lengths:** Stores the sizes of both input arrays.
- **Temporary Array:** Creates an array with enough space for all elements.
- **First Loop:** Copies elements from `nums1`.
- **Second Loop:** Copies elements from `nums2` after the first array.
- **Sorting:** `Arrays.sort(result)` arranges all elements in ascending order.
- **Median Calculation:**
  - Odd length: Returns the middle element.
  - Even length: Calculates the average of the two middle elements.
- **Return:** Returns the calculated median.

## 6. Dry Run

**Input:**

```text
nums1 = [1,3]
nums2 = [2]
```

**Step 1: Initialize**

```text
n = 2
m = 1

result = [0,0,0]
```

**Step 2: Copy nums1**

```text
result = [1,3,0]
```

**Step 3: Copy nums2**

```text
result = [1,3,2]
```

**Step 4: Sort the array**

```text
result = [1,2,3]
```

**Step 5: Calculate median**

```text
Total length = 3

Length is odd.

Median = result[3 / 2]
       = result[1]
       = 2
```

**Final Output:**

```text
2.0
```

## 7. Expected Output

```text
2.0
```

## 8. Important Observations and Edge Cases

- Works when either input array is empty.
- Handles both odd and even combined array lengths.
- Uses an additional array to store all elements.
- Does not satisfy the problem's required logarithmic runtime complexity.
- Sorting makes this approach less efficient than binary-search partitioning.

## 9. Key Concepts Learned

- Combining two arrays.
- Using Java's `Arrays.sort()`.
- Finding the median of an array.
- Handling odd and even array lengths.
- Understanding time and auxiliary space complexity.

---

# Approach 2: Binary Search Partition

**Java Solution File:** `BinarySearch.java`

## 1. Approach Explanation

This is the optimal approach using binary search and partitioning.

Instead of merging or sorting the arrays, the algorithm divides both arrays into left and right partitions.

The goal is to find a partition where:

- The left partition contains half of the combined elements.
- Every element on the left is less than or equal to every element on the right.

Binary search is performed on the shorter array to achieve logarithmic time complexity.

Once a valid partition is found, the median is calculated using the boundary elements.

## 2. Algorithm Steps

1. Check whether `nums1` is longer than `nums2`.
2. If it is longer, swap the arrays using recursion.
3. Initialize `low = 0` and `high = n`.
4. Calculate the required left partition size:

   `half = (n + m + 1) / 2`

5. Perform binary search while `low <= high`.
6. Calculate the partition positions:

   - `i = (low + high) / 2`
   - `j = half - i`

7. Identify the four boundary elements:

   - `left1`: Element immediately before the partition in `nums1`.
   - `right1`: Element immediately after the partition in `nums1`.
   - `left2`: Element immediately before the partition in `nums2`.
   - `right2`: Element immediately after the partition in `nums2`.

8. Use `Integer.MIN_VALUE` and `Integer.MAX_VALUE` when a partition reaches an array boundary.

9. Check whether the partition is valid:

   `left1 <= right2 && left2 <= right1`

10. If the partition is valid:
    - For an odd total length, return `max(left1, left2)`.
    - For an even total length, return the average of `max(left1, left2)` and `min(right1, right2)`.

11. If `left1 > right2`, move the partition in `nums1` to the left.

12. Otherwise, move the partition in `nums1` to the right.

13. Repeat until a valid partition is found.

## 3. Data Structures Used

- **int[] nums1:** Shorter sorted input array.
- **int[] nums2:** Longer sorted input array.
- **Integer.MIN_VALUE:** Represents negative infinity at a left boundary.
- **Integer.MAX_VALUE:** Represents positive infinity at a right boundary.
- **Primitive variables:** Store partition positions and boundary values.

## 4. Complexity Analysis

- **Time Complexity:** O(log(min(m, n)))
  - Binary search operates on the shorter array.
  - The search space is reduced by approximately half in each iteration.

- **Auxiliary Space Complexity:** O(1)
  - Only a constant number of variables are used.
  - No additional array or collection is created.

## 5. Java Code Explanation

**Lines 1–2: Method Declaration**

Defines the solution class and the method that returns the median as a `double`.

**Lines 3–5: Ensure the Shorter Array**

```java
if (nums1.length > nums2.length){
    return findMedianSortedArrays(nums2,nums1);
}
```

If `nums1` is longer, the arrays are swapped through a recursive call.

This ensures binary search always operates on the shorter array.

**Lines 6–7: Array Lengths**

```java
int n = nums1.length;
int m = nums2.length;
```

Stores the lengths of both arrays.

**Lines 8–9: Binary Search Boundaries**

```java
int low = 0;
int high = n;
```

Initializes the search range for the partition in `nums1`.

**Line 10: Calculate Half**

```java
int half = (n + m + 1)/2;
```

Calculates how many elements must be present in the combined left partition.

Adding `1` handles odd-sized combined arrays.

**Lines 11–13: Find Partition Positions**

```java
int i = (low + high)/2;
int j = half - i;
```

- `i` represents the partition position in `nums1`.
- `j` represents the partition position in `nums2`.

Together, they ensure the left partition contains the required number of elements.

**Lines 14–17: Identify Boundary Elements**

```java
int left1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
int right1 = (i == n) ? Integer.MAX_VALUE : nums1[i];

int left2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
int right2 = (j == m) ? Integer.MAX_VALUE : nums2[j];
```

These variables identify the elements immediately around the two partitions.

Sentinel values handle cases where a partition is at the beginning or end of an array.

**Lines 19–20: Validate Partition**

```java
if ((left1 <= right2) && (left2 <= right1))
```

Checks whether the largest elements on the left are less than or equal to the smallest elements on the right.

**Lines 21–22: Odd Total Length**

```java
if ((n + m) % 2 == 1){
    return Math.max(left1,left2);
}
```

For an odd number of elements, the median is the largest element in the left partition.

**Lines 23–25: Even Total Length**

```java
else{
    return ((double) Math.max(left1,left2) + Math.min(right1,right2))/2.0;
}
```

For an even number of elements, the median is the average of:

- The largest element on the left.
- The smallest element on the right.

**Lines 27–29: Move Partition Left**

```java
else if (left1 > right2){
    high = i - 1;
}
```

The partition in `nums1` is too far right, so reduce the search range.

**Lines 30–32: Move Partition Right**

```java
else{
    low = i + 1;
}
```

The partition in `nums1` is too far left, so increase the search range.

**Final Lines: Fallback Return**

```java
return 0.0;
```

This is theoretically unreachable for valid problem inputs because a valid partition always exists.

## 6. Dry Run

**Input:**

```text
nums1 = [1,3]
nums2 = [2]
```

### Step 1: Ensure the shorter array

Initially:

```text
nums1 = [1,3]
nums2 = [2]
```

Since `nums1` is longer, the arrays are swapped.

After swapping:

```text
nums1 = [2]
nums2 = [1,3]

n = 1
m = 2
```

### Step 2: Initialize binary search

```text
low = 0
high = 1

half = (1 + 2 + 1) / 2
     = 2
```

### Step 3: First iteration

Calculate partition positions:

```text
i = (0 + 1) / 2 = 0
j = 2 - 0 = 2
```

Partition:

```text
nums1 = [] | [2]
nums2 = [1,3] | []
```

Boundary values:

```text
left1  = Integer.MIN_VALUE
right1 = 2

left2  = 3
right2 = Integer.MAX_VALUE
```

Check:

```text
left1 <= right2  → true
left2 <= right1  → false
```

The partition is invalid because `3 > 2`.

Move the partition in `nums1` to the right:

```text
low = i + 1
    = 1
```

### Step 4: Second iteration

Current search range:

```text
low = 1
high = 1
```

Calculate partition positions:

```text
i = (1 + 1) / 2 = 1
j = 2 - 1 = 1
```

Partition:

```text
nums1 = [2] | []
nums2 = [1] | [3]
```

Boundary values:

```text
left1  = 2
right1 = Integer.MAX_VALUE

left2  = 1
right2 = 3
```

Check:

```text
left1 <= right2  → 2 <= 3          → true
left2 <= right1  → 1 <= MAX_VALUE  → true
```

Both conditions are true.

**Valid partition found!**

### Step 5: Calculate median

```text
Total length = 1 + 2 = 3

3 is odd.

Median = max(left1, left2)
       = max(2, 1)
       = 2
```

**Final Output:**

```text
2.0
```

## 7. Expected Output

```text
2.0
```

## 8. Important Observations and Edge Cases

- Binary search is always performed on the shorter array.
- Works when either input array is empty.
- Sentinel values handle partitions at array boundaries.
- The `+1` in the half calculation handles odd-sized arrays.
- The algorithm supports both odd and even combined lengths.
- The fallback `return 0.0` is theoretically unreachable for valid inputs.
- The solution achieves logarithmic time complexity without merging or sorting the arrays.

## 9. Key Concepts Learned

- Binary search on sorted arrays.
- Partition-based problem solving.
- Finding a median without merging arrays.
- Handling array boundaries using sentinel values.
- Understanding odd and even partition sizes.
- Recursive swapping of input arrays.
- Achieving O(log(min(m, n))) time complexity.

---

# Approach Comparison

| Feature | Sorting | Binary Search Partition |
|---|---|---|
| Technique | Sorting | Binary Search |
| Time Complexity | O((m+n) log(m+n)) | O(log(min(m,n))) |
| Auxiliary Space | O(m+n) | O(1) |
| Additional Array | Yes | No |
| Meets Required Complexity | No | Yes |
| Optimal | No | Yes |

## Conclusion

The sorting approach is straightforward and useful for understanding median calculation, but it does not satisfy the problem's required logarithmic runtime complexity.

The binary search partition approach is the optimal solution because it searches only the shorter array and calculates the median without creating a merged array.

**Best Approach:** Binary Search Partition
