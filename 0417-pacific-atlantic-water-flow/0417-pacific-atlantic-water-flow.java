class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        boolean pacific[][]=new boolean [m][n];
        boolean atlantic[][]=new boolean[m][n];
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<m;i++){
            dfs(i,0,heights,pacific);
            dfs(i,n-1,heights,atlantic);
        }
        for(int j=0;j<n;j++){
            dfs(0,j,heights,pacific);
            dfs(m-1,j,heights,atlantic);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(pacific[i][j] && atlantic[i][j]){
                    res.add(Arrays.asList(i,j));
                }
            }
        }
        return res;
    }
    public void dfs(int r , int c , int[][]heights , boolean[][] ocean){
        if(ocean[r][c]){
            return;
        }
        ocean[r][c] = true;
        int dr[]=new int []{-1,1,0,0};
        int dc[]=new int []{0,0,-1,1};
        for(int i=0;i<4;i++){
            int nr = r+dr[i];
            int nc=c+dc[i];
            if(nr<0||nr>=heights.length||nc<0||nc>=heights[0].length){
                continue;
            }
            if(heights[nr][nc]>=heights[r][c]){
                dfs(nr,nc,heights,ocean);
            }
        }
    }
}