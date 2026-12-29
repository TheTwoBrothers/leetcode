class Solution {
    int pre[];
    int dp[];
    int n;
    int help(int mask, int score[]) {

        if(mask == (1 << n) - 1)
            return 0;
        if(dp[mask] != -1)
            return dp[mask];
        int count = Integer.bitCount(mask) + 1;
        int ans = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++)
        {
            if((mask & (1 << i)) != 0)
                continue;
            if((pre[i] & mask) == pre[i])
            {
                int cur = score[i]*count+help(mask | (1 << i), score);

                ans = Math.max(ans, cur);
            }
        }

        return dp[mask] = ans;
    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        pre = new int[n];
        for(int a[] : edges)
        {
            int u = a[0];
            int v = a[1];
            pre[v] |= (1 << u);
        }
        dp = new int[1 << n];
        Arrays.fill(dp, -1);
        return help(0, score);
    }
}