class Solution {

    int[][] calc(char s[])
    {
        int n = s.length;
        int ans[][] = new int[n][27];

        for(int k = 1; k <= 26; k++)
        {
            int freq[] = new int[26];
            int l = 0;
            int dist = 0;

            for(int r = 0; r < n; r++)
            {
                if(freq[s[r] - 'a']++ == 0)
                    dist++;

                while(dist > k)
                {
                    if(--freq[s[l] - 'a'] == 0)
                        dist--;

                    l++;
                }

                ans[r][k] = r - l + 1;
            }
        }

        return ans;
    }

    public int countMagicalPairs(String s) {

        int n = s.length();

        char ch[] = s.toCharArray();

        int left[][] = calc(ch);

        String rev = new StringBuilder(s).reverse().toString();

        int right[][] = calc(rev.toCharArray());

        long ans = 0;

        for(int i = 0; i < n - 1; i++)
        {
            int idx = n - 2 - i;

            for(int j = 1; j <= 26; j++)
            {
                long l = left[i][j] - left[i][j-1];

                long r = right[idx][j] - right[idx][j-1];

                ans += l * r;
            }
        }

        return(int) ans;
    }
}