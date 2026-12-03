
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if(n > m) return false;

        HashMap<Character,Integer> map = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();

        for(char c : s1.toCharArray()) {
            map.put(c,map.getOrDefault(c,0)+1);
        }

        int low=0;
        int high=0;

        while(high<m) {
            char s = s2.charAt(high);
            map2.put(s,map2.getOrDefault(s,0)+1);

            if(high-low+1 > n) {
                char x = s2.charAt(low);

                if(map2.get(x)==1) map2.remove(x);
                else map2.put(x,map2.get(x)-1);

                low++;
            }

            if(high-low+1 == n && map.equals(map2)) {
                return true;
            }

            high++;
        }

        return false;
    }
}
