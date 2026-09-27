/*
url : https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
label : Green

Approach — Max Profit

Traverse the array once.

Keep minPrice = minimum price seen so far.
For each price:
calculate profit = price - minPrice.
If profit <= 0, update minPrice with price then continue loop.
Update maxProfit if this profit is greater.
Return maxProfit.

Idea: At every day, treat it as the selling day and use the cheapest price seen before it as the buying price.

Time: O(n)
Space: O(1)
*/

class Solution {
    public int maxProfit(int[] prices) {
        int minL=Integer.MAX_VALUE,profit=0,mProfit=0;
        for(int price:prices)
        {
            profit=price-minL;
            if(profit<=0)
            {
                minL=price;
                continue;
            }
            if(mProfit<profit)
                mProfit=profit;
            
        }
        return mProfit;
    }
}
