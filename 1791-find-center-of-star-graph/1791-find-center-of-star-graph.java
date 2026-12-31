class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int n = edges.length+1;
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        for(int [] row : edges){
            int u = row[0];
            int v = row[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        for(int i=1;i<=n;i++){
            if(adj.get(i).size()==n-1) return i;
        }

        return -1;
    }
}