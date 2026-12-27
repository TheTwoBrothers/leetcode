class Solution {
    public long appealSum(String s) {
        long ans=0;
        int last[]=new int [26];
        for(int i=0;i<26;i++)last[i]=-1;
        long cur=0;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

             cur+=i-last[ch-'a'];
            last[ch-'a']=i;
            ans+=cur;
        }
        return ans;
    }
}