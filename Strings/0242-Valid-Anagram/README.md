# Valid Anagram (242)

## Problem Information
- Difficulty: Easy
- LeetCode URL: https://leetcode.com/problems/valid-anagram/
- Topics: Hash Table, String, Sorting

## Problem Statement
Given two strings s and t, return true if t is an anagram of s, and false otherwise.

## Input and Output
- **Input:** two strings s and t consisting of lowercase English letters.
- **Output:** a boolean value indicating whether t is an anagram of s.

## Examples
**Example 1**
- Input: s = "anagram", t = "nagaram"
- Output: true
- Explanation: Both strings contain the same characters with the same frequencies.

**Example 2**
- Input: s = "rat", t = "car"
- Output: false
- Explanation: The strings have different character compositions.

## Constraints
- 1 ≤ s.length, t.length ≤ 5 * 10⁴
- s and t consist of lowercase English letters.

## Submitted Approach
The solution sorts the characters of both strings and then checks if the sorted arrays are identical.

## Algorithm Explanation
1. If the lengths of s and t differ, return false.
2. Convert s and t to character arrays.
3. Sort both character arrays.
4. Compare the sorted arrays for equality and return the result.

## Data Structures Used
- `char[]` arrays to hold the characters of each string.
- `java.util.Arrays` utility for sorting and equality checking.

## Complexity Analysis
- **Time Complexity:** O(n log n), where n is the length of the strings (sorting dominates).
- **Auxiliary Space Complexity:** O(n) for the two character arrays.

## Java Code Explanation
- **Line 1:** `import java.util.Arrays;` – imports utility methods for array operations.
- **Line 3:** `class Solution {` – defines the LeetCode solution class.
- **Line 4:** `public boolean isAnagram(String s, String t) {` – method signature.
- **Line 5‑6:** Checks length mismatch; returns false if lengths differ.
- **Line 8‑9:** Converts both strings to `char[]` named `a` and `b`.
- **Line 11‑12:** Sorts both character arrays in ascending order.
- **Line 14:** Returns the result of `Arrays.equals(a, b)`, which is true only if the sorted arrays match element‑by‑element.

## Dry Run (Example 1)
Input: s = "anagram", t = "nagaram"
1. Lengths are both 7 → continue.
2. `a = ['a','n','a','g','r','a','m']`, `b = ['n','a','g','a','r','a','m']`.
3. After sorting: `a = ['a','a','a','g','m','n','r']`, `b = ['a','a','a','g','m','n','r']`.
4. `Arrays.equals(a, b)` evaluates to true.
5. Method returns true.

## Expected Output
For the above example the method returns **true** because the two strings are anagrams.

## Important Observations and Edge Cases
- If the strings have different lengths, they cannot be anagrams.
- The algorithm works for the given constraint of lowercase English letters; for Unicode characters a different counting method would be needed.
- Sorting modifies the character arrays in‑place; no additional data structures beyond the arrays are required.

## Key Concepts Learned
- Converting strings to character arrays.
- Using `Arrays.sort` to order characters.
- Comparing arrays with `Arrays.equals`.
- Simple length check as a quick rejection test.

## Java Solution File
The implementation is stored in **Sorting.java**.

---

## Approach: Frequency counting using a fixed-size integer array of length 26 to track character differences between the two strings.

**Java file:** `HashMap.java`

### Explanation
The solution checks length equality, uses a 26‑element integer array to store the net frequency of each lowercase letter while scanning both strings once, and finally ensures all frequencies are zero to confirm an anagram.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

### Key Concepts
Frequency counting, character indexing with offset, linear time string processing, constant‑space algorithm.
