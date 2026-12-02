class Solution {
    public int maxProfit(int[] prices) {
        int res=0;
        int curr=prices[0];

        for(int i=1;i<prices.length;i++){
            int prof = Math.max(0,prices[i]-curr);
            curr = Math.min(curr,prices[i]);
            res=Math.max(prof,res);
        }

        return res;
    }
}