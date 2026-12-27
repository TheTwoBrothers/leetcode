class Solution {
    public int totalStrength(int[] strength) {
        int n = strength.length;
        int mod = 1000000007;

        long prefix[] = new long[n + 1];
        long prefix2[] = new long[n + 2];

        for(int i = 0; i < n; i++)
        {
            prefix[i + 1] = (prefix[i] + strength[i]) % mod;
        }
        for(int i = 0; i <= n; i++)
        {
            prefix2[i + 1] = (prefix2[i] + prefix[i]) % mod;
        }

        int leftMin[] = new int[n];
        int rightMin[] = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < n; i++)
        {
            while(!st.isEmpty() && strength[st.peek()] >= strength[i])
                st.pop();

            leftMin[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st = new Stack<>();

        for(int i = n - 1; i >= 0; i--)
        {
            while(!st.isEmpty() && strength[st.peek()] > strength[i])
                st.pop();

            rightMin[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        long ans = 0;

        for(int i = 0; i < n; i++)
        {
            int prev = leftMin[i];
            int next = rightMin[i];

            long a = (prefix2[next + 1] - prefix2[i + 1] + mod) % mod;

            long b = (prefix2[i + 1] - prefix2[prev + 1] + mod) % mod;

            long cur = ((i - prev) * a % mod
                       - (next - i) * b % mod + mod) % mod;

            cur = cur * strength[i] % mod;

            ans = (ans + cur) % mod;
        }

        return (int)ans;
    }
}