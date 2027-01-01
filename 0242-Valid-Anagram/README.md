# Valid Anagram (242)

## Problem Information
- **Difficulty**: Easy
- **LeetCode URL**: https://leetcode.com/problems/valid-anagram/
- **Topics**: Hash Table, String, Sorting

## Problem Statement
Given two strings `s` and `t`, return `true` if `t` is an **anagram** of `s`, and `false` otherwise.

An anagram means that the two strings contain the same characters with exactly the same frequencies, possibly in a different order.

## Input and Output
- **Input**: Two strings `s` and `t` consisting of lowercase English letters.
- **Output**: A boolean value – `true` if `t` is an anagram of `s`, otherwise `false`.

## Examples
| s | t | Output | Explanation |
|---|---|--------|-------------|
| "anagram" | "nagaram" | true | Both strings contain the same letters with the same counts. |
| "rat" | "car" | false | The letters differ, so they are not anagrams. |

## Constraints
- `1 <= s.length, t.length <= 5 * 10^4`
- `s` and `t` consist of lowercase English letters.

## Brute Force (ArrayList removal)

### Algorithm Explanation
1. **Length Check** – If the two strings have different lengths, they cannot be anagrams; return `false`.
2. **Populate List** – Create an empty `ArrayList<Character>` and add every character of `s` to it.
3. **Remove Matching Characters** – Iterate over each character in `t` and remove one occurrence of that character from the list using `remove(Character.valueOf(...))`.
4. **Result Determination** – After processing all characters, if the list is empty, every character from `s` found a counterpart in `t`; return `true`. Otherwise, return `false`.

### Data Structures Used
- **ArrayList<Character>** – Holds the characters of the first string and allows removal of a specific character.

### Complexity Analysis
- **Time Complexity**: **O(n²)** where *n* is the length of the strings. Adding *n* characters is O(n). Each of the *n* removals may scan up to O(n) elements in the list, leading to quadratic time.
- **Auxiliary Space Complexity**: **O(n)** for the `ArrayList` that stores the characters of `s`.

### Java Code Explanation
- **Import Statement** – `import java.util.*;` brings in `ArrayList` and other utilities.
- **Method Signature** – `public boolean isAnagram(String s, String t)` matches LeetCode's required format.
- **Length Equality Check** – Lines 5‑7 return `false` immediately when lengths differ.
- **List Creation** – Line 8 creates the `ArrayList<Character>` named `a`.
- **Populate List** – Lines 9‑11 loop over `s`, adding each character to `a`.
- **Removal Loop** – Lines 12‑14 loop over `t`, removing the first occurrence of each character from `a`. `Character.valueOf` converts the primitive `char` to its wrapper so that `remove(Object)` is invoked.
- **Final Check** – Lines 15‑19 return `true` if `a` is empty, otherwise `false`.

### Dry Run (Example: s = "anagram", t = "nagaram")
1. Lengths are both 7 → continue.
2. After populating the list: `a = [a, n, a, g, r, a, m]`.
3. Process each character of `t`:
   - Remove `'n'` → `a = [a, a, g, r, a, m]`
   - Remove `'a'` → `a = [a, g, r, a, m]`
   - Remove `'g'` → `a = [a, r, a, m]`
   - Remove `'a'` → `a = [r, a, m]`
   - Remove `'r'` → `a = [a, m]`
   - Remove `'a'` → `a = [m]`
   - Remove `'m'` → `a = []`
4. List is empty → method returns `true`.

### Expected Output
For the above example the method returns **true**, indicating that "nagaram" is an anagram of "anagram".

### Important Observations and Edge Cases
- The algorithm correctly handles duplicate characters because each removal deletes only one occurrence.
- If `t` contains a character not present in `s`, the removal fails, leaving the list non‑empty and resulting in `false`.
- The initial length check eliminates cases where the strings differ in size, saving unnecessary work.
- The quadratic time complexity makes this solution unsuitable for the upper constraint (`5 * 10^4`) in performance‑critical contexts.

### Key Concepts Learned
- Using `ArrayList` for dynamic collections.
- Autoboxing with `Character` and the difference between `remove(int index)` and `remove(Object o)`.
- Brute‑force multiset comparison by explicit element removal.
- Importance of early exit checks (length comparison).

## Java Solution File
`BruteForce.java`

---

## Sorting

**Java File:** `Sorting.java`

### Approach Explanation

The solution converts both input strings to character arrays, sorts each array, and then checks whether the sorted arrays are identical. If the lengths differ, it returns false immediately.

### Algorithm Steps

1. If the lengths of s and t differ, return false.
2. Convert s to a char array a.
3. Convert t to a char array b.
4. Sort array a using Arrays.sort.
5. Sort array b using Arrays.sort.
6. Compare the sorted arrays with Arrays.equals and return the result.

### Data Structures Used

Two primitive char[] arrays are used to hold the characters of the input strings after conversion. No additional collections are employed.

### Complexity Analysis

- **Time Complexity:** O(n log n) where n is the length of the strings. The dominant cost is sorting the two character arrays.
- **Auxiliary Space Complexity:** O(n) auxiliary space. Two char[] arrays of size n are created; the in‑place quicksort uses O(log n) stack space, which is dominated by the arrays themselves.

### Java Code Explanation

1: import java.util.*; // Imports utility classes needed for Arrays.
2: class Solution { // LeetCode expects a class named Solution.
3:     public boolean isAnagram(String s, String t) { // Method signature required by the problem.
4:         if (s.length() != t.length()){ // Quick length check; unequal lengths cannot be anagrams.
5:             return false; // Return false early if lengths differ.
6:         }
7:         char[] a = s.toCharArray(); // Convert first string to a mutable char array.
8:         char[] b = t.toCharArray(); // Convert second string to a mutable char array.
9:         Arrays.sort(a); // Sort characters of the first string in ascending order.
10:         Arrays.sort(b); // Sort characters of the second string in ascending order.
11:         return Arrays.equals(a,b); // Compare the two sorted arrays element‑by‑element; true if identical.
12:     }
13: } // End of class.

### Dry Run

Example: s = "anagram", t = "nagaram".
Step 1: Lengths are both 7, so continue.
Step 2: a = ['a','n','a','g','r','a','m']; b = ['n','a','g','a','r','a','m'].
Step 3: After sorting, a becomes ['a','a','a','g','m','n','r']; b becomes ['a','a','a','g','m','n','r'].
Step 4: Arrays.equals compares each position; all match, so the method returns true.

### Expected Output

true

### Observations and Edge Cases

• The algorithm works only for lowercase English letters as guaranteed by the constraints; it does not handle Unicode or case‑insensitive comparisons.
• An early length check avoids unnecessary work for strings of different sizes.
• Sorting incurs O(n log n) time, which is acceptable for the given limits (n ≤ 5·10⁴).
• The solution uses O(n) extra space for the two character arrays; this could be reduced with a counting array (HashMap/array) but is not required for an easy‑level solution.

### Key Concepts Learned

• Converting String to char[] with toCharArray().
• In‑place sorting of primitive arrays using Arrays.sort (dual‑pivot quicksort).
• Comparing arrays for equality with Arrays.equals.
• Early exit pattern based on length mismatch.
