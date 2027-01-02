class Solution {
    public int secondHighest(String s) {
        int highest =-1;
        int second =-1;

        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int val = c-'0';
                if(val>highest){
                    second=highest;
                    highest=val;
                }else if(val!=highest && val>second){
                    second=val;
                }
            }
        }
        return second;
    }
}