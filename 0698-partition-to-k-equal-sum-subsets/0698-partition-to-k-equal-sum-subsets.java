class Solution {
    int block;
    int n;
    Boolean dp[];

    boolean help(int mask, int mod, int nums[])
    {
        if(mask == (1 << n) - 1)
            return mod == 0;

        if(dp[mask] != null)
            return dp[mask];

        boolean ans = false;

        for(int i = 0; i < n; i++)
        {
            if((mask & (1 << i)) == 0)
            {
                if(mod + nums[i] > block)
                    continue;

                int newMod = (mod + nums[i]) % block;

                ans |= help(mask | (1 << i), newMod, nums);
            }
        }

        return dp[mask] = ans;
    }

    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        n = nums.length;

        for(int i = 0; i < n; i++)
            sum += nums[i];

        if(sum % k != 0)
            return false;

        block = sum / k;

        dp = new Boolean[1 << n];

        return help(0, 0, nums);
    }
}