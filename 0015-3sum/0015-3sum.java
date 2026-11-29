class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(nums);

        for(int i=0;i<nums.length;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            List<Integer> curr = new ArrayList<>();
            int low=i+1;
            int high=nums.length-1;
            int target = -nums[i];

            while(low<high){
                int sum = nums[low]+ nums[high];
                if(sum==target) {
                    curr.add(nums[i]);
                    curr.add(nums[low]);
                    curr.add(nums[high]);
                    res.add(new ArrayList<>(curr));
                    curr.clear();
                    low++;
                    high--;
                    
                    while(low<high && nums[low]==nums[low-1]) low++;
                    while(low<high && nums[high]==nums[high+1]) high--;
                } 

                else if(sum<target) low++;
                else high--;
            }
        }

        return res;
    }
}