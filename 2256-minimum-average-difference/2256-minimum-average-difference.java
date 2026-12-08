
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] suff = new int[n];

        long sum = 0;

        for(int i = 0; i < n; i++) {
            sum += nums[i];
            pre[i] = (int)(sum / (i + 1));
        }

        sum = 0;

        for(int i = n - 1; i > 0; i--) {
            sum += nums[i];
            suff[i - 1] = (int)(sum / (n - i));
        }

        int res = Integer.MAX_VALUE;
        int idx = -1;

        for(int i = 0; i < n; i++) {
            int diff = Math.abs(pre[i] - suff[i]);

            if(diff < res) {
                res = diff;
                idx = i;
            }
        }

        return idx;
    }
}
