class Solution
{
    int dp[];

    int help(int mask, int n)
    {
        if(mask == (1 << n) - 1)
            return 1;

        if(dp[mask] != -1)
            return dp[mask];

        int ans = 0;
        int pos = Integer.bitCount(mask) + 1;

        for(int i = 1; i <= n; i++)
        {
            if((mask & (1 << (i-1))) != 0)
                continue;

            if(pos % i == 0 || i % pos == 0)
            {
                ans += help(mask | (1 << (i-1)), n);
            }
        }

        return dp[mask] = ans;
    }

    public int countArrangement(int n)
    {
        dp = new int[1 << n];
        Arrays.fill(dp, -1);

        return help(0, n);
    }
}