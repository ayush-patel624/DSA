class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length+1;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int [] row : edges){
            int u = row[0];
            int v = row[1];

            map.put(u,map.getOrDefault(u,0)+1);
            map.put(v,map.getOrDefault(v,0)+1);
        }

        for(int i : map.keySet()){
            if(map.get(i)==n-1) return i;
        }

        return -1;
    }
}