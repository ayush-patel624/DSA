
class Solution {
    int r2, c2;
    
    void dfs(int[][] land, int r, int c) {
        int m = land.length, n = land[0].length;

        if(r<0 || c<0 || r>=m || c>=n || land[r][c]==0)
            return;

        land[r][c] = 0;

        r2 = Math.max(r2,r);
        c2 = Math.max(c2,c);

        dfs(land,r+1,c);
        dfs(land,r-1,c);
        dfs(land,r,c+1);
        dfs(land,r,c-1);
    }

    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        List<int[]> ans = new ArrayList<>();

        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(land[i][j]==1) {
                    r2 = i;
                    c2 = j;

                    dfs(land,i,j);

                    ans.add(new int[]{i,j,r2,c2});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
