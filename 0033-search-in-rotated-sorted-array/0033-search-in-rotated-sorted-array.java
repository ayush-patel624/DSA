class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int low=0;
        int high = n-1;

        while(low<=high){
            int mid = (low+high)/2;
            if(nums[mid]==target) return mid;

            if(nums[mid]>nums[n-1]){
                if(target<nums[mid] && target >= nums[0]) high=mid-1;
                else low=mid+1;
            }else{
                if(target>nums[mid] && target <=nums[n-1]) low=mid+1;
                else high=mid-1;
            }
        }

        return -1;
    }
}