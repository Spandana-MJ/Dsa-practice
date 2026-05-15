/*optimal solution:

You are given an array prices where prices[i] is the price of a given stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.

 

Example 1:

Input: prices = [7,1,5,3,6,4]
Output: 5*/

/* optimal solution 
Time:0(n)
space:0(1) */


class Solution {
    public int maxProfit(int[] prices) {
       int profit=0;
       int minPrice=prices[0];
       for(int i=1;i<prices.length;i++)
       {
        
        if(prices[i]<minPrice)
        {
            minPrice=prices[i];
        }
        profit=Math.max(profit,prices[i]-minPrice);
       }
    return profit;
    }
}