
class Solution {
    List<List<Integer>> res = new ArrayList<>();

    void helper(int[] nums, int idx, List<Integer> arr) {
        if(idx == nums.length) {
            res.add(new ArrayList<>(arr));
            return;
        }

        helper(nums, idx + 1, new ArrayList<>(arr));
        arr.add(nums[idx]);
        helper(nums, idx + 1, new ArrayList<>(arr));
    }

    public List<List<Integer>> subsets(int[] nums) {
        helper(nums, 0, new ArrayList<>());
        return res;
    }
}
