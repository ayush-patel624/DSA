class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int res=0;
        Stack<Integer> st = new Stack<>();

        for(int i=0;i<=n;i++){
            int curr = (i==n) ? 0 : heights[i];

            while(!st.isEmpty() && heights[st.peek()]>curr){
                int height = heights[st.pop()];
                int nse =i;
                int pse = st.isEmpty() ? -1 : st.peek();

                int width = nse-pse-1;
                res = Math.max(res,height*width);
            }
            st.push(i);
        }

        return res;
    }
}