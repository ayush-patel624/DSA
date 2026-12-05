class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long low=1;
        long high=0;

        for(int i:piles)
            high=Math.max(high,i);

        while(low<=high){
            long mid=low+(high-low)/2;

            long hour=hours(piles,mid);

            if(hour<=h){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return (int)low;
    }

    long hours(int[] piles,long k){
        long res=0;

        for(int i:piles){
            res+=(i+k-1)/k;
        }

        return res;
    }
}