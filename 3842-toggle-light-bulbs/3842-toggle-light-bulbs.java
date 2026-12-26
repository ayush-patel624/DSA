class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int [] map = new int[101];
        for(int i : bulbs) {
            if(map[i]==0) map[i]=1;
            else map[i]=0;
        }
        List<Integer> res = new ArrayList<>();
        for(int i=1;i<=100;i++) if(map[i]==1) res.add(i);
        return res;
    }
}