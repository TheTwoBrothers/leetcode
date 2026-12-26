class Solution {
    public int largestPathValue(String colors, int[][] edges) {
        int n=colors.length();
        int m=edges.length;

        int dp[][]=new int[n][26];

        int indeg[]=new int[n];
        int count=0;
        List<Integer>adj[]=new List[n];
        for(int i=0;i<n;i++)
           adj[i]=new ArrayList<>();

        for(int i=0;i<m;i++)
        {
            int u=edges[i][0];
            int v=edges[i][1];

            indeg[v]++;
            adj[u].add(v);
        }
        Queue<Integer>q=new LinkedList<>();

        for(int i=0;i<n;i++)
        {
            if(indeg[i]==0)
            {
                q.add(i);
                char color=colors.charAt(i);
                dp[i][color-'a']++;
            }
        }

        while(!q.isEmpty())
        {
            int node=q.poll();
            count++;
            for(int i=0;i<adj[node].size();i++)
            {
                int next=adj[node].get(i);
                indeg[next]--;
                for(int j=0;j<26;j++)
                {
                    dp[next][j]=Math.max(dp[next][j],dp[node][j]);
                }
                if(indeg[next]==0)
                {
                    q.add(next);
                    char color=colors.charAt(next);
                    dp[next][color-'a']++;
                }
            }
        }
        if(count<n)
          return -1;

        int ans=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<26;j++)
            {
                ans=Math.max(ans,dp[i][j]);
            }
        } 
        return ans; 
    }
}