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
