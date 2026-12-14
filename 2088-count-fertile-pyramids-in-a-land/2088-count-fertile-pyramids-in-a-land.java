class Solution {
    public int countPyramids(int[][] grid) {
            int n = grid.length;
            int m = grid[0].length;
    for(int i = 0; i< n; i++){
        int tmp = 0;
        for(int j = 0; j<m; j++){
            if(grid[i][j] == 0){
                tmp = 0;
            }else{
                tmp++;
            }
            grid[i][j] = tmp;
        }    
        tmp = 0;
        for(int j = m-1; j>=0; j--){
            if(grid[i][j] == 0 ){
                tmp=0;
            }else {
                tmp++;
            }
            grid[i][j] = Math.min(grid[i][j], tmp);
        }
    }
    int ans = 0;
    for(int i=0; i<n; i++){
        for(int j=0;j<m;j++){
            if(grid[i][j] == 0) continue;
            int k = 0;
            while( k+i < n && grid[k+i][j] > k ) k++;
            ans += k - 1;
            k = 0;
            while(i-k>=0 && grid[i-k][j] > k) k++;
            ans += k - 1;
        }
    }
    return ans;
}   
    }
