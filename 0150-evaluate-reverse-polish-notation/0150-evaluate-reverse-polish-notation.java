class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(String s : tokens){
            if(s.equals("+")){
                int second = st.pop();
                int first= st.pop();
                int res = first+second;
                st.push(res);
            }else if(s.equals("-")){
                int second = st.pop();
                int first= st.pop();
                int res = first-second;
                st.push(res);
            }else if(s.equals("*")){
                int second = st.pop();
                int first= st.pop();
                int res = first*second;
                st.push(res);
            }else if(s.equals("/")){
                int second = st.pop();
                int first= st.pop();
                int res = first/second;
                st.push(res);
            }else{
                int res = Integer.parseInt(s);
                st.push(res);
            }
        }

        return st.pop();
    }
}