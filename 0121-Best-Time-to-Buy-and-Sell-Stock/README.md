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

---

## Greedy

**Java file:** `Greedy.java`

### Explanation
The solution scans the price array once, keeping track of the smallest price seen so far (the best day to buy) and the largest profit achievable by selling on the current day. If a new lower price appears, it becomes the new buying candidate; otherwise, the potential profit is evaluated and the maximum profit is updated. The final maximum profit is returned, or 0 if no profitable transaction exists.

### Algorithm Explanation
1. Initialise minPrice to Integer.MAX_VALUE and maxProfit to 0.
2. Iterate over each price in the input array.
3. If the current price is lower than minPrice, update minPrice.
4. Otherwise, compute profit = price - minPrice and update maxProfit with the larger of the existing maxProfit and this profit.
5. After the loop, return maxProfit.

### Data Structures Used
Primitive int variables (minPrice, maxProfit) and the input int[] array; iteration uses Java's enhanced for‑loop.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

### Java Code Explanation
Line 1: Define class Solution as required by LeetCode.
Line 2: Declare method maxProfit that receives an int[] prices and returns an int.
Line 3: Initialise minPrice with the largest possible int value so any real price will be smaller.
Line 4: Initialise maxProfit to 0 because profit cannot be negative.
Line 5: Begin enhanced for‑loop to visit each price in the array.
Line 6‑8: If the current price is less than the smallest price seen so far, assign it to minPrice (a better buying day).
Line 9‑10: Otherwise, calculate the profit of selling today after buying at minPrice and update maxProfit if this profit is larger.
Line 12: After processing all days, return the maximum profit found.
Line 13: Close method.
Line 14: Close class.

### Dry Run
Example: prices = [7,1,5,3,6,4]
- Initialise minPrice = INF, maxProfit = 0.
- price=7: 7 < INF → minPrice=7.
- price=1: 1 < 7 → minPrice=1.
- price=5: 5 >= 1 → profit=5-1=4 → maxProfit=4.
- price=3: 3 >= 1 → profit=3-1=2 → maxProfit stays 4.
- price=6: 6 >= 1 → profit=6-1=5 → maxProfit=5.
- price=4: 4 >= 1 → profit=4-1=3 → maxProfit stays 5.
Loop ends, return 5.

### Expected Output
5

### Important Observations and Edge Cases
• If the price sequence is strictly decreasing, minPrice keeps updating and maxProfit remains 0, which correctly represents no profitable transaction.
• The algorithm works for the minimum allowed length (1) by returning 0, because the loop never finds a selling day after a buying day.
• All operations are O(1) per element, making the solution linear time and constant extra space.
• No additional data structures (e.g., stacks, hash maps) are required.

### Key Concepts
Greedy algorithm, single‑pass scanning, tracking a running minimum, profit calculation, handling of edge cases where no profit is possible.
