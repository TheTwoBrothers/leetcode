class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer>st=new Stack<>();
        st.push(-1);
        int ans=0;
        int idx=-1;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

            if(ch==')')
            {
                st.pop();
                if(st.isEmpty())
                   st.push(i);
                ans=Math.max(ans,i-st.peek());   
                
                
            }
            else
            {
                st.push(i);
            }
        }
        return ans;
    }
}