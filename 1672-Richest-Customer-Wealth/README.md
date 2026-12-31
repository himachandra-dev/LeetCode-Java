# Richest Customer Wealth (1672)

## Problem Information
- Difficulty: Easy
- LeetCode URL: https://leetcode.com/problems/richest-customer-wealth/
- Topics: Array, Matrix

## Problem Statement
You are given an m x n integer grid `accounts` where `accounts[i][j]` is the amount of money the i‑th customer has in the j‑th bank. Return the wealth that the richest customer has. A customer's wealth is the sum of money in all their bank accounts. The richest customer is the one with the maximum wealth.

## Input and Output
- **Input:** `int[][] accounts` – a 2‑D array representing customers (rows) and their bank balances (columns).
- **Output:** `int` – the maximum wealth among all customers.

## Examples
**Example 1**
- Input: `[[1,2,3],[3,2,1]]`
- Output: `6`
- Explanation: Both customers have wealth 6, so the richest wealth is 6.

**Example 2**
- Input: `[[1,5],[7,3],[3,5]]`
- Output: `10`
- Explanation: The second customer’s wealth is 10, which is the maximum.

**Example 3**
- Input: `[[2,8,7],[7,1,3],[1,9,5]]`
- Output: `17`

## Constraints
- `1 <= m, n <= 50`
- `1 <= accounts[i][j] <= 100`

## Brute Force
### Algorithm Explanation
1. Initialise `max` to 0.
2. For each customer (row) in `accounts`:
   a. Compute the sum of all bank balances in that row.
   b. Update `max` with the larger of the current `max` and the row sum.
3. Return `max`.

### Data Structures Used
- The input 2‑D `int` array `accounts`.
- Primitive integers `max`, `sum`, and loop indices.

### Complexity Analysis
- **Time Complexity:** O(m × n) – each element is visited exactly once while summing rows.
- **Auxiliary Space Complexity:** O(1) – only a few integer variables are used; the input array is not counted.

### Java Code Explanation
- `public int maximumWealth(int[][] accounts)`: method signature.
- `int max = 0;` – stores the richest wealth found so far.
- Outer `for` loop iterates over each customer (`i` from 0 to `accounts.length‑1`).
- Inside the loop, `int sum = 0;` resets the wealth accumulator for the current customer.
- Inner `for` loop adds each bank balance `accounts[i][j]` to `sum`.
- After the inner loop, `max = Math.max(max, sum);` updates the richest wealth.
- After processing all customers, `return max;` yields the answer.

### Dry Run (Example 1)
Input: `[[1,2,3],[3,2,1]]`
- Initialise `max = 0`.
- Customer 0: sum = 1+2+3 = 6 → `max = max(0,6) = 6`.
- Customer 1: sum = 3+2+1 = 6 → `max = max(6,6) = 6`.
- Loop ends, return `max = 6`.

### Expected Output
For the above example the method returns `6`, which matches the problem’s expected result.

### Important Observations and Edge Cases
- Works for a single customer or a single bank because the loops handle length = 1.
- All balances are positive, so initializing `max` to 0 is safe.
- The algorithm does not modify the input array.

### Key Concepts Learned
- Nested loops for matrix traversal.
- Accumulating sums.
- Using `Math.max` to keep track of a running maximum.
- Basic array indexing in Java.

## Java Solution File
`BruteForce.java`
