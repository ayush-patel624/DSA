
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        List<int[]> ans = new ArrayList<>();
        int[][] dir = {{0,1},{1,0},{0,-1},{-1,0}};

        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(land[i][j] == 1) {
                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i,j});
                    land[i][j] = 0;

                    int r2 = i, c2 = j;

                    while(!q.isEmpty()) {
                        int[] curr = q.poll();
                        int r = curr[0], c = curr[1];

                        r2 = Math.max(r2,r);
                        c2 = Math.max(c2,c);

                        for(int[] d : dir) {
                            int nr = r+d[0], nc = c+d[1];

                            if(nr>=0 && nr<m && nc>=0 && nc<n
                               && land[nr][nc] == 1) {
                                land[nr][nc] = 0;
                                q.offer(new int[]{nr,nc});
                            }
                        }
                    }

                    ans.add(new int[]{i,j,r2,c2});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
