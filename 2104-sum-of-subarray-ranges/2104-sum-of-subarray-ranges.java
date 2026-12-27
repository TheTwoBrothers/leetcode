class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        int leftMin[] = new int[n];
        int rightMin[] = new int[n];

        int leftMax[] = new int[n];
        int rightMax[] = new int[n];

        Stack<Integer> st = new Stack<>();

        
        for(int i = 0; i < n; i++)
        {
            while(!st.isEmpty() && nums[st.peek()] >= nums[i])
                st.pop();

            leftMin[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st = new Stack<>();

      
        for(int i = n - 1; i >= 0; i--)
        {
            while(!st.isEmpty() && nums[st.peek()] > nums[i])
                st.pop();

            rightMin[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        st = new Stack<>();

        
        for(int i = 0; i < n; i++)
        {
            while(!st.isEmpty() && nums[st.peek()] <= nums[i])
                st.pop();

            leftMax[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st = new Stack<>();

    
        for(int i = n - 1; i >= 0; i--)
        {
            while(!st.isEmpty() && nums[st.peek()] < nums[i])
                st.pop();

            rightMax[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        long ans = 0;

        for(int i = 0; i < n; i++)
        {
            long min = 1L * nums[i] * (i - leftMin[i]) * (rightMin[i] - i);

            long max = 1L * nums[i] * (i - leftMax[i]) * (rightMax[i] - i);

            ans += max - min;
        }

        return ans;
    }
}