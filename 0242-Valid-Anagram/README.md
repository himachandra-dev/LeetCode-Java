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

---

## Counting Array

**Java File:** `CountingArray.java`

### Approach Explanation

The solution counts how many times each lowercase letter appears in the first string and subtracts the count for the second string using a fixed-size array of length 26. If after processing both strings every counter is zero, the two strings are anagrams.

### Algorithm Steps

1. If s.length() != t.length(), return false.
2. Create an int[26] array called count, initialized to zeros.
3. For each index i from 0 to s.length()-1: increment count[s.charAt(i) - 'a'] and decrement count[t.charAt(i) - 'a'].
4. After the loop, scan the count array; if any entry is non‑zero, return false.
5. If all entries are zero, return true.

### Data Structures Used

int[] count (size 26) – stores the net frequency difference between characters of s and t.

### Complexity Analysis

- **Time Complexity:** O(n) where n is the length of the input strings (they have equal length after the initial length check). The algorithm makes a single pass over the characters.
- **Auxiliary Space Complexity:** O(1) auxiliary space. The only extra data structure is an int[26] array, whose size does not depend on the input size.

### Java Code Explanation

Line 1: import java.util.*; – imports the utility package (not used in this solution but harmless).
Line 3: class Solution { – LeetCode expects a class named Solution.
Line 4: public boolean isAnagram(String s, String t) { – method signature required by the problem.
Line 5-7: if (s.length() != t.length()) { return false; } – early exit when lengths differ, because anagrams must have identical length.
Line 8: int[] count = new int[26]; – creates a frequency array for the 26 lowercase English letters.
Line 9-11: for (int i = 0; i < s.length(); i++) { count[s.charAt(i) - 'a']++; count[t.charAt(i) - 'a']--; } – iterates over both strings simultaneously; the first statement increments the slot for the character from s, the second decrements the slot for the character from t.
Line 12-15: for (int j = 0; j < count.length; j++) { if (count[j] != 0) { return false; } } – checks whether any character has a non‑zero net count; a non‑zero value means the two strings differ in that character's frequency.
Line 16: return true; – all counts are zero, therefore s and t are anagrams.
Line 17: } – closes the method.
Line 18: } – closes the class.

### Dry Run

Example: s = "anagram", t = "nagaram".
- Lengths are both 7, so the algorithm proceeds.
- count array starts as all zeros.
- i=0: s[0]='a' → count[0] becomes 1; t[0]='n' → count[13] becomes -1.
- i=1: s[1]='n' → count[13] becomes 0; t[1]='a' → count[0] becomes 0.
- i=2: s[2]='a' → count[0] becomes 1; t[2]='g' → count[6] becomes -1.
- i=3: s[3]='g' → count[6] becomes 0; t[3]='a' → count[0] becomes 0.
- i=4: s[4]='r' → count[17] becomes 1; t[4]='r' → count[17] becomes 0.
- i=5: s[5]='a' → count[0] becomes 1; t[5]='a' → count[0] becomes 0.
- i=6: s[6]='m' → count[12] becomes 1; t[6]='m' → count[12] becomes 0.
- After the loop, every entry in count is 0. The second loop finds no non‑zero entry and the method returns true.

### Expected Output

true – the two strings contain exactly the same letters with the same frequencies, so they are anagrams.

### Observations and Edge Cases

• The algorithm relies on the constraint that the strings contain only lowercase English letters; otherwise the fixed size of 26 would be insufficient.
• An early length check avoids unnecessary work when the strings differ in size.
• Using a single array and a single pass makes the solution both time‑optimal (O(n)) and space‑optimal (O(1) auxiliary).
• For Unicode or case‑insensitive scenarios, the array would need to be replaced by a HashMap<Character,Integer> or a larger frequency table.

### Key Concepts Learned

• Frequency counting
• Character arithmetic (char - 'a')
• Fixed‑size auxiliary array as a lightweight hash table
• Early exit conditions
• Linear time algorithms
