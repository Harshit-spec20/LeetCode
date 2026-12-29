class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = 1 << n;
        int[] dp = new int[fullMask];
        java.util.Arrays.fill(dp, Integer.MIN_VALUE / 4);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            int curProfit = dp[mask];
            if (curProfit < 0) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;

            for (int u = 0; u < n; u++) {
                int bit = 1 << u;
                if ((mask & bit) != 0) {
                    continue;
                }
                if ((mask & prereqMask[u]) == prereqMask[u]) {
                    int nextMask = mask | bit;
                    int candidate = curProfit + score[u] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[fullMask - 1];
    }
}