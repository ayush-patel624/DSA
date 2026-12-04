class Solution {
    public String minWindow(String s, String t) {

        if(s.length()<t.length() || t.equals("")) return "";

        HashMap<Character,Integer> need = new HashMap<>();
        HashMap<Character,Integer> aval = new HashMap<>();

        for(char c:t.toCharArray())
            need.put(c,need.getOrDefault(c,0)+1);

        int low=0, high=0;
        int formed=0;
        int rlow=-1, res=Integer.MAX_VALUE;

        while(high<s.length()){

            char c=s.charAt(high);
            aval.put(c,aval.getOrDefault(c,0)+1);

            if(need.containsKey(c) && aval.get(c).intValue()==need.get(c).intValue())
                formed++;

            while(formed==need.size()){

                if(high-low+1<res){
                    res=high-low+1;
                    rlow=low;
                }

                char x=s.charAt(low);

                aval.put(x,aval.get(x)-1);

                if(need.containsKey(x) && aval.get(x)<need.get(x))
                    formed--;

                if(aval.get(x)==0) aval.remove(x);

                low++;
            }

            high++;
        }

        return rlow==-1 ? "" : s.substring(rlow,rlow+res);
    }
}