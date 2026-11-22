class Solution {
    public void dfs(int r , int c , int[][] heights , boolean[][] vis , int[] dr , int[] dc){
        vis[r][c] = true;
        int n = heights.length;
        int m = heights[0].length;
        for(int i = 0;i < 4;i++){
            int nr = r + dr[i];
            int nc = c + dc[i];
            if(nr >= 0 && nr < n && nc >= 0 && nc < m && !vis[nr][nc] && heights[nr][nc] >= heights[r][c]){
                dfs(nr , nc , heights , vis , dr , dc);
            }
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];
        int[] dr = {-1 , 1 , 0 , 0};
        int[] dc = {0 , 0 , -1 , 1};
        for(int r = 0;r < n;r++){
            dfs(r , 0 , heights , pacific , dr , dc);
        }
        for(int c = 0;c < m;c++){
            dfs(0 , c , heights , pacific , dr , dc);
        }
        for(int r = 0;r < n;r++){
            dfs(r , m-1 , heights , atlantic , dr , dc);
        }
        for(int c = 0;c < m;c++){
            dfs(n-1 , c , heights , atlantic , dr , dc);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(int r = 0;r < n;r++){
            for(int c = 0;c < m;c++){
                if(pacific[r][c] && atlantic[r][c]){
                    ans.add(Arrays.asList(r , c));
                }
            }
        }
        return ans;
    }
}
