class Solution {
    public boolean isPalindrome(String s) {
        s  = s.toLowerCase();

        StringBuilder sb = new StringBuilder();

        for(char c : s.toCharArray()){
            if(Character.isLetterOrDigit(c)) sb.append(c);
        }

        int low=0;
        int high = sb.length()-1;

        while(low<high){
            if(sb.charAt(low)!=sb.charAt(high)) return false;
            low++;
            high--;
        }

        return true;
    }
}