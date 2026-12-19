class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0,j=0;

        while(i<s.length() && j<words.length){
            int k=0;
            while(k<words[j].length() && i<s.length()){
                if(s.charAt(i)!=words[j].charAt(k)) return false;
                i++;
                k++;
            }
            if(k<words[j].length()) return false;
            j++;
        }

        return i==s.length();
    }
}