class Solution {
    public int countPyramids(int[][] grid) {
        int r = grid.length, c = grid[0].length, total = 0;
        int[][] up = new int[r][c], down = new int[r][c];
        for (int i = r - 1; i >= 0; i--) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 0) continue;
                down[i][j] = (i == r - 1 || j == 0 || j == c - 1) ? 1 : 1 + Math.min(down[i + 1][j], Math.min(down[i + 1][j - 1], down[i + 1][j + 1]));
                total += down[i][j] - 1;
            }
        }
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 0) continue;
                up[i][j] = (i == 0 || j == 0 || j == c - 1) ? 1 : 1 + Math.min(up[i - 1][j], Math.min(up[i - 1][j - 1], up[i - 1][j + 1]));
                total += up[i][j] - 1;
            }
        }
        return total;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna