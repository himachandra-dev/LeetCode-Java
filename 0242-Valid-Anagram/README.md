# 242. Valid Anagram

## Problem Information

- **Difficulty:** Easy
- **LeetCode:** [Valid Anagram](https://leetcode.com/problems/valid-anagram/)
- **Topics:** Hash Table, String, Sorting

## Problem Statement

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

An anagram contains the same characters with exactly the same frequencies, possibly in a different order.

## Input and Output

- **Input:** Two strings `s` and `t` consisting of lowercase English letters.
- **Output:** `true` if the strings are anagrams; otherwise, `false`.

## Examples

| s | t | Output |
|---|---|---|
| `"anagram"` | `"nagaram"` | `true` |
| `"rat"` | `"car"` | `false` |

## Constraints

- `1 <= s.length, t.length <= 5 * 10^4`
- `s` and `t` consist of lowercase English letters.

---

## 1. Brute Force (ArrayList Removal)

**Java File:** `BruteForce.java`

### Approach Explanation

Store all characters of the first string in an `ArrayList`. Iterate through the second string and remove one matching occurrence for each character. If the list becomes empty, both strings contain the same characters with identical frequencies.

### Algorithm Steps

1. Check whether the lengths of both strings are equal. If not, return `false`.
2. Create an `ArrayList<Character>`.
3. Add every character of `s` to the list.
4. Iterate through `t` and remove one matching character from the list.
5. Return `true` if the list is empty; otherwise, return `false`.

### Data Structures Used

- `ArrayList<Character>` – Stores the characters of the first string and supports removing individual occurrences.

### Complexity Analysis

- **Time Complexity:** O(n²) – Each removal may require searching and shifting elements in the list.
- **Auxiliary Space Complexity:** O(n) – The list stores up to n characters.

### Java Code Explanation

1. `import java.util.*;` – Imports Java utility classes.
2. Check whether the string lengths are equal.
3. Create an `ArrayList<Character>` named `a`.
4. Use a loop to insert every character of `s`.
5. Iterate through `t` and remove matching characters using `Character.valueOf()`.
6. Check whether the list is empty.
7. Return `true` if all characters were removed; otherwise, return `false`.

### Dry Run

**Input:** `s = "anagram"`, `t = "nagaram"`

| Operation | Remaining List |
|---|---|
| Initial list | `[a, n, a, g, r, a, m]` |
| Remove `n` | `[a, a, g, r, a, m]` |
| Remove `a` | `[a, g, r, a, m]` |
| Remove `g` | `[a, r, a, m]` |
| Remove `a` | `[r, a, m]` |
| Remove `r` | `[a, m]` |
| Remove `a` | `[m]` |
| Remove `m` | `[]` |

The list becomes empty, so the method returns `true`.

### Expected Output

`true`

### Observations and Edge Cases

- Handles repeated characters by removing only one occurrence at a time.
- Returns `false` if a character cannot be found.
- The length check avoids unnecessary processing.
- Quadratic time complexity makes this approach inefficient for large inputs.

### Key Concepts Learned

- Java ArrayList operations.
- Character wrapper classes and autoboxing.
- Difference between `remove(int)` and `remove(Object)`.
- Brute-force character matching.

---

## 2. Sorting

**Java File:** `Sorting.java`

### Approach Explanation

Convert both strings into character arrays and sort them. If the sorted arrays are identical, the original strings contain the same characters with the same frequencies and are therefore anagrams.

### Algorithm Steps

1. Compare the lengths of both strings. If they differ, return `false`.
2. Convert both strings into character arrays.
3. Sort both arrays using `Arrays.sort()`.
4. Compare the sorted arrays using `Arrays.equals()`.
5. Return the comparison result.

### Data Structures Used

- Two `char[]` arrays – Store the characters of both strings.

### Complexity Analysis

- **Time Complexity:** O(n log n) – Sorting both character arrays.
- **Auxiliary Space Complexity:** O(n) – Two character arrays of size n are created. Sorting may also require implementation-dependent additional space.

### Java Code Explanation

1. Import the Java utility package for array operations.
2. Check whether the lengths of `s` and `t` are equal.
3. Convert `s` into character array `a`.
4. Convert `t` into character array `b`.
5. Sort `a` using `Arrays.sort(a)`.
6. Sort `b` using `Arrays.sort(b)`.
7. Compare both arrays using `Arrays.equals(a, b)`.
8. Return `true` if both sorted arrays match.

### Dry Run

**Input:** `s = "anagram"`, `t = "nagaram"`

| Stage | Array A | Array B |
|---|---|---|
| Initial | `[a,n,a,g,r,a,m]` | `[n,a,g,a,r,a,m]` |
| After sorting | `[a,a,a,g,m,n,r]` | `[a,a,a,g,m,n,r]` |
| Comparison | Equal | Equal |

Both arrays are identical, so the method returns `true`.

### Expected Output

`true`

### Observations and Edge Cases

- Sorting places identical characters in the same order.
- Repeated characters are handled correctly.
- The length check avoids unnecessary sorting.
- This approach supports the lowercase English letter constraints of the problem.

### Key Concepts Learned

- String-to-character-array conversion using `toCharArray()`.
- Java array sorting using `Arrays.sort()`.
- Array comparison using `Arrays.equals()`.
- Sorting-based problem solving.

---

## 3. Character Frequency Counting

**Java File:** `CountingArray.java`

### Approach Explanation

Use an integer array of size 26 to track the frequency difference between the two strings. Increment the count for every character in `s` and decrement the corresponding count for every character in `t`.

If every count is zero after processing both strings, they are anagrams.

### Algorithm Steps

1. Check whether the lengths of both strings are equal. If not, return `false`.
2. Create an integer array `count` of size 26.
3. Iterate through both strings simultaneously.
4. Increment the frequency of the character from `s`.
5. Decrement the frequency of the character from `t`.
6. Check every position in the frequency array.
7. If any count is non-zero, return `false`.
8. Otherwise, return `true`.

### Data Structures Used

- `int[] count` – A fixed-size array containing 26 elements, representing the lowercase English alphabet.

### Complexity Analysis

- **Time Complexity:** O(n) – One traversal of both strings followed by a traversal of the fixed-size frequency array.
- **Auxiliary Space Complexity:** O(1) – The frequency array always contains exactly 26 elements.

### Java Code Explanation

1. Import the Java utility package (not required by the actual counting logic).
2. Check whether the lengths of `s` and `t` are equal.
3. Create `int[] count = new int[26]` to store character frequencies.
4. Iterate through both strings using a single loop.
5. `count[s.charAt(i) - 'a']++` increments the frequency of the current character in `s`.
6. `count[t.charAt(i) - 'a']--` decrements the frequency of the corresponding character in `t`.
7. Iterate through the frequency array.
8. If any element is non-zero, return `false`.
9. If all elements are zero, return `true`.

### Dry Run

**Input:** `s = "anagram"`, `t = "nagaram"`

Initially, all 26 frequency values are zero.

| Index | Character in s | Character in t | Relevant frequency change |
|---|---|---|---|
| 0 | a | n | a: +1, n: -1 |
| 1 | n | a | n: 0, a: 0 |
| 2 | a | g | a: +1, g: -1 |
| 3 | g | a | g: 0, a: 0 |
| 4 | r | r | r: 0 |
| 5 | a | a | a: 0 |
| 6 | m | m | m: 0 |

After processing all characters, every frequency is zero.

Therefore, the method returns `true`.

### Expected Output

`true`

### Observations and Edge Cases

- Handles repeated characters correctly through frequency counting.
- A non-zero frequency indicates that the strings contain different character counts.
- The length check provides an early exit.
- The implementation assumes lowercase English letters (`a`–`z`), as guaranteed by the problem constraints.
- This is the most efficient of the three submitted approaches in terms of time and auxiliary space.

### Key Concepts Learned

- Character frequency counting.
- Character arithmetic using `char - 'a'`.
- Fixed-size arrays.
- Simultaneous traversal of two strings.
- Linear-time algorithm design.

---

## Approach Comparison

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| ArrayList Removal | O(n²) | O(n) |
| Sorting | O(n log n) | O(n) |
| Frequency Counting | O(n) | O(1) |

## Conclusion

This problem demonstrates three different ways to verify anagrams:

1. **ArrayList Removal:** Matches and removes individual characters.
2. **Sorting:** Sorts both strings and compares their character arrays.
3. **Frequency Counting:** Tracks character frequencies using a fixed-size array.

Frequency counting provides the best time and auxiliary-space complexity among these three submitted approaches.
