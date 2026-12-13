class Solution {
    char shift(char c , int x){
        return (char) (c+x);
    }
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        int n = s.length();
        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            if(i%2==0){
                sb.append(c);
            }else{
                c = s.charAt(i-1);
                char x = s.charAt(i);
                sb.append(shift(c,x-'0'));
            }
        }

        return sb.toString();
    }
}