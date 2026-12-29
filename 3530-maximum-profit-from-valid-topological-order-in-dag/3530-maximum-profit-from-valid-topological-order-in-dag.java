class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n], dp = new int[1 << n];
        for (int[] e : edges) need[e[1]] |= 1 << e[0];
        java.util.Arrays.fill(dp, 1, 1 << n, -1);
        
        for (int m = 0; m < (1 << n); m++) {
            if (dp[m] < 0) continue;
            int p = Integer.bitCount(m) + 1;
            for (int i = 0; i < n; i++)
                if ((m & (1 << i)) == 0 && (m & need[i]) == need[i])
                    dp[m | (1 << i)] = Math.max(dp[m | (1 << i)], dp[m] + score[i] * p);
        }
        return dp[(1 << n) - 1];
    }
}
