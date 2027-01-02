class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        helper(nums,0,set,new ArrayList<>());
        return res;
    }

    void helper(int [] nums, int idx ,HashSet<Integer>set , ArrayList<Integer> list){
        if(idx==nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])) continue;
            list.add(nums[i]);
            set.add(nums[i]);
            helper(nums,idx+1,set,list);
            list.remove(list.size()-1);
            set.remove(nums[i]);
        }
    }
}