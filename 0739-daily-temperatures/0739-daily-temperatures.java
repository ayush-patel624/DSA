class Solution {
    static class P{
        int idx;
        int temp;

        public P(int idx, int temp){
            this.idx=idx;
            this.temp=temp;
        }
    };
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int [] res = new int[n];

        Stack<P> st = new Stack<>();

        for(int i=n-1;i>=0;i--){
            int temp = temperatures[i];
            if(st.isEmpty()){
                st.push(new P(i,temp));
            }else{
                while(!st.isEmpty()){
                    P top = st.pop();
                    if(top.temp>temp){
                        res[i]=top.idx-i;
                        st.push(top);
                        break;
                    }
                }
                st.push(new P(i,temp));
            }
        }

        return res;
    }
}