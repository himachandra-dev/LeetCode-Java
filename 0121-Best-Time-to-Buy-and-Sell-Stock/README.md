# Best Time to Buy and Sell Stock (Problem 121)

## Problem Information
- Difficulty: Easy
- LeetCode URL: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
- Topics: Array, Dynamic Programming

## Problem Statement
You are given an array prices where prices[i] is the price of a given stock on the i‑th day. You may complete at most one transaction (buy one day and sell on a later day). Return the maximum possible profit. If no profit can be made, return 0.

## Input and Output
- Input: int[] prices, length 1 to 10⁵, each price between 0 and 10⁴.
- Output: int representing the maximum profit.

## Examples
**Example 1**
Input: [7,1,5,3,6,4]  
Output: 5  
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6‑1 = 5.

**Example 2**
Input: [7,6,4,3,1]  
Output: 0  
Explanation: No transaction yields profit, so the answer is 0.

## Constraints
- 1 ≤ prices.length ≤ 10⁵
- 0 ≤ prices[i] ≤ 10⁴

## Brute Force
The submitted solution checks every possible pair of buy‑day and sell‑day, computes the profit, and keeps the largest profit found.

## Algorithm Explanation
1. Initialise maxProfit to 0.
2. For each index i from 0 to prices.length‑1 (potential buy day):
   a. For each index j from i+1 to prices.length‑1 (potential sell day):
      i. Compute profit = prices[j] – prices[i].
      ii. If profit > maxProfit, update maxProfit.
3. After all pairs have been examined, return maxProfit.

## Data Structures Used
- The input int[] array.
- Primitive int variables: maxProfit, profit, i, j.

## Complexity Analysis
- **Time Complexity:** O(n²) because of the two nested loops over the array.
- **Auxiliary Space Complexity:** O(1) – only a few integer variables are used regardless of input size.

## Java Code Explanation
- `int maxProfit = 0;` – stores the best profit found so far.
- Outer `for` loop (`i`) iterates over every possible buying day.
- Inner `for` loop (`j`) iterates over every later day that could be a selling day.
- `int profit = prices[j] - prices[i];` computes profit for the current pair.
- `if (profit > maxProfit) { maxProfit = profit; }` updates the answer when a better profit is discovered.
- `return maxProfit;` returns the maximum profit after all pairs have been examined.

## Dry Run (Example 1)
Array: [7,1,5,3,6,4]

- i = 0 (price 7): j runs 1..5, profits = -6,-2,-4,-1,-3 → maxProfit stays 0.
- i = 1 (price 1): j = 2 profit 4 → maxProfit = 4; j = 3 profit 2 (no change); j = 4 profit 5 → maxProfit = 5; j = 5 profit 3 (no change).
- Remaining i values produce profits ≤ 5, so final maxProfit = 5.

## Expected Output
For the first example the method returns 5; for the second example it returns 0.

## Important Observations and Edge Cases
- If the prices are strictly decreasing, no positive profit exists; the algorithm correctly returns 0.
- When the array contains a single element, the inner loop never executes and the result is 0, which satisfies the problem constraints.
- The algorithm does not modify the input array.

## Key Concepts Learned
- Enumerating all pairs with nested loops.
- Maintaining a running maximum.
- Handling cases where no profitable transaction exists.

## Java Solution File
BruteForce.java