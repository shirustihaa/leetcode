
class Solution {
    public int minimumOperations(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[n][10];

        for (int i = 0; i < n; i++) {
            int[] cnt = new int[10];

            // Count frequency of each digit in the column
            for (int j = 0; j < m; j++) {
                cnt[grid[j][i]]++;
            }

            for (int j = 0; j < 10; j++) {
                int cost = m - cnt[j];

                if (i == 0) {
                    dp[i][j] = cost;
                } else {
                    dp[i][j] = Integer.MAX_VALUE;

                    for (int k = 0; k < 10; k++) {
                        if (k != j) {
                            dp[i][j] = Math.min(
                                dp[i][j],
                                dp[i - 1][k] + cost
                            );
                        }
                    }
                }
            }
        }

        int ans = Integer.MAX_VALUE;

        for (int j = 0; j < 10; j++) {
            ans = Math.min(ans, dp[n - 1][j]);
        }

        return ans;
    }
}
