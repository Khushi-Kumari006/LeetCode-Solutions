class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length; 
        List<int[]> groups = new ArrayList<>();
        for (int r = 0; r < m; r++) { 
            for (int c = 0; c < n; c++) {
                if (land[r][c] == 0) continue; 
                if (r > 0 && land[r - 1][c] == 1) continue;
                if (c > 0 && land[r][c - 1] == 1) continue;
                int r2 = r, c2 = c; // Step 5
                while (r2 + 1 < m && land[r2 + 1][c] == 1) r2++;
                while (c2 + 1 < n && land[r][c2 + 1] == 1) c2++;
                groups.add(new int[]{r, c, r2, c2});
            }
        }
        return groups.toArray(new int[0][]);
    }
}