class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }

        for(int [] row : operations){
            int curr = row[0];
            int nxt = row[1];

            int idx = map.get(curr);
            nums[idx]=nxt;
            map.remove(curr);
            map.put(nxt,idx);
        }

        return nums;
    }
}