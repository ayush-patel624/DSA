class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int [] pre = new int[n];
        int [] suf = new int[n];

        Arrays.fill(pre,1);
        Arrays.fill(suf,1);

        for(int i=1;i<n;i++){
            pre[i]=pre[i-1]*nums[i-1];
        }

        for(int i=n-2;i>=0;i--){
            suf[i]=suf[i+1]*nums[i+1];
        }

        // for(int i : pre) System.out.print(i + " ");
        // System.out.println();
        // System.out.println();
        // for(int i : suf) System.out.print(i + " ");

        int [] res = new int[n];

        for(int i=0;i<n;i++){
            res[i]=pre[i]*suf[i];
        }

        return res;
    }
}