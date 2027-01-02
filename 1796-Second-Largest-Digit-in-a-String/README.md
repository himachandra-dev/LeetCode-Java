# Second Largest Digit in a String (1796)

## Problem Information
- Difficulty: Easy
- LeetCode URL: https://leetcode.com/problems/second-largest-digit-in-a-string/
- Topics: Hash Table, String

## Problem Statement
Given an alphanumeric string `s`, return the **second largest** numerical digit that appears in `s`, or `-1` if it does not exist. An alphanumeric string consists of lowercase English letters and digits.

## Input and Output
- **Input:** A single string `s` containing only lowercase letters and digits.
- **Output:** An integer representing the second largest distinct digit found in `s`, or `-1` when such a digit does not exist.

## Examples

**Example 1**
- Input: `s = "dfa12321afd"`
- Output: `2`
- Explanation: The digits that appear are `[1, 2, 3]`. The second largest digit is `2`.

**Example 2**
- Input: `s = "abc1111"`
- Output: `-1`
- Explanation: The only digit present is `1`; therefore a second largest digit does not exist.

## Constraints
- `1 <= s.length <= 500`
- `s` consists only of lowercase English letters and digits.

## Two Variables Tracking Largest and Second Largest

### Algorithm Explanation
1. Initialise two integer variables `largest` and `second` to `-1`. The value `-1` serves as a sentinel indicating that no digit has been recorded yet.
2. Scan the string from left to right. For each character:
   - If the character is a digit (`'0'` … `'9'`), convert it to its numeric value by subtracting `'0'`.
   - If this digit is greater than `largest`, shift the current `largest` to `second` and store the new digit in `largest`.
   - Otherwise, if the digit is **strictly** less than `largest` but greater than `second`, update `second` with this digit.
3. After the loop finishes, `second` holds the second largest distinct digit, or remains `-1` if such a digit does not exist. Return `second`.

### Data Structures Used
- Primitive integers (`largest`, `second`). No collections or auxiliary data structures are required, giving constant extra space.

### Complexity Analysis
- **Time Complexity:** `O(n)`, where `n` is the length of the input string. Each character is examined exactly once.
- **Auxiliary Space Complexity:** `O(1)`. Only a fixed number of integer variables are used regardless of input size.

### Java Code Explanation
1. `int largest = -1; int second = -1;` – set up sentinel values.
2. `for (int i = 0; i < s.length(); i++) {` – iterate over every character.
3. `char ch = s.charAt(i);` – obtain the current character.
4. `if (ch >= '0' && ch <= '9') {` – check if it is a digit using ASCII range.
5. `int digit = ch - '0';` – convert the character digit to its integer value.
6. `if (digit > largest) {` – a new maximum digit is found.
7. `second = largest;` – the previous maximum becomes the candidate for second largest.
8. `largest = digit;` – update the maximum.
9. `} else if (digit < largest && digit > second) {` – the digit is smaller than the current maximum but larger than the current second maximum.
10. `second = digit;` – update the second largest.
11. `}` – close the inner conditional blocks.
12. `}` – close the loop.
13. `return second;` – output the result.

### Dry Run
Using the official example `"dfa12321afd"`:
- Start: `largest = -1`, `second = -1`.
- Characters `d`, `f`, `a` are ignored (not digits).
- `'1'` → digit `1`: `1 > -1` → `second = -1`, `largest = 1`.
- `'2'` → digit `2`: `2 > 1` → `second = 1`, `largest = 2`.
- `'3'` → digit `3`: `3 > 2` → `second = 2`, `largest = 3`.
- `'2'` → digit `2`: `2 < 3` but `2 == second`, no change.
- `'1'` → digit `1`: `1 < 3` and `1 < 2`, no change.
- Remaining letters are ignored.
- Loop ends; `second` equals `2`, which is returned.

### Expected Output
For the example above the method returns `2` because the distinct digits are `{1,2,3}` and the second largest among them is `2`.

### Important Observations and Edge Cases
- **No digits:** Both variables stay `-1`; the method correctly returns `-1`.
- **Only one distinct digit:** `largest` is set, `second` remains `-1`. Example: `"abc1111"` → output `-1`.
- **Repeated digits:** The algorithm only updates `second` when a digit is *strictly* less than `largest`, preventing duplicates from being counted as the second largest.
- **Maximum possible digit:** The algorithm works for any digit `0`‑`9` because comparisons are numeric.

### Key Concepts Learned
- Converting character digits to integers using ASCII arithmetic.
- Maintaining running extrema with constant‑space variables (a greedy‑style update).
- Handling sentinel values to represent "not found" conditions.

## Java Solution File
TwoVariables.java
