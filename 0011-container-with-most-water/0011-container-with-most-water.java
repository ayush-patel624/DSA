class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int res=0;
        int left=0;
        int right=n-1;

        while(left<right){
            int curr = Math.abs((Math.min(height[right],height[left])) * (right-left));
            res = Math.max(curr,res);
            if(height[left]<height[right]) left++;
            else right--;
        }

        return res;
    }
}