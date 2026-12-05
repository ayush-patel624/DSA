class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(char c : s.toCharArray()){
            if(st.isEmpty()){
                st.push(c);
                continue;
            }
            char x = st.peek();
            if(Math.abs((c-'a')-(x-'a'))==1 || Math.abs((c-'a')-(x-'a'))==25 ) st.pop();
            else st.push(c);
        }

        if(st.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}