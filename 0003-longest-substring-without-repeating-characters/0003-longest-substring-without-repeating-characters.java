class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int res=0;
        int n = s.length();
        int low=0;
        int high=0;

        if(n==0 || n==1) return n;

        set.add(s.charAt(high));
        high++;

        while(high<n){
            while(set.contains(s.charAt(high))){
                set.remove(s.charAt(low));
                low++;
            }
            res=Math.max(res,high-low+1);
            set.add(s.charAt(high));
            high++;
        }
        return res;
    }
}