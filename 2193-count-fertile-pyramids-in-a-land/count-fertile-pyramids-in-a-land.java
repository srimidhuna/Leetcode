class Solution {
    public int countPyramids(int[][] grid) {
        int m=grid.length, n=grid[0].length;
        int[][] dp= new int[m][n];
        int res=0;
        for(int i=m-2;i>=0;i--){
            for(int j=1;j<n-1;j++){
                if(grid[i][j]==1 && grid[i+1][j-1]==1 && grid[i+1][j]==1 && grid[i+1][j+1]==1){
                    dp[i][j]= 1+ Math.min(dp[i+1][j-1], Math.min(dp[i+1][j], dp[i+1][j+1]));
                    res+=dp[i][j];
                }
            }
        }
        for(int[] row:dp){
            Arrays.fill(row,0);
        }
        for(int i=1;i<m;i++){
            int curr=0;
            for(int j=1;j<n-1;j++){
                if(grid[i][j]==1 && grid[i-1][j-1]==1 && grid[i-1][j]==1 && grid[i-1][j+1]==1){
                    dp[i][j]= 1+ Math.min(dp[i-1][j-1], Math.min(dp[i-1][j], dp[i-1][j+1]));
                    res+=dp[i][j];
                }
            }
        }
        return res;
    }
}