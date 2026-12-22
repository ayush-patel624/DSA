class Solution {
    public int minDeletion(String s, int k) {
        int [] freq = new int[26];
        for(char c : s.toCharArray()){
            freq[c-'a']++;
        }
        int distinct =0;
        for(int i : freq) if(i!=0) distinct++;
        if(distinct-k<=0) return 0;
        int toRemove = distinct-k;
        int res=0;
        Arrays.sort(freq);
        int i=0;
        while(toRemove>0){
            if(freq[i]!=0){
                res+=freq[i];
                toRemove--;
            }
            i++;
        }
        return res;
    }
}