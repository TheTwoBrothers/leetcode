class Solution {
    public int maximalNetworkRank(int n, int[][] roads) {
       int deg[]=new int[n];
        int adj[][]=new int[100][100];
       for(int i=0;i<roads.length;i++)
       {
            int u=roads[i][0];
            int v=roads[i][1];
            adj[u][v]=1;
            adj[v][u]=1;
            deg[u]++;
            deg[v]++;
       }
       int ans=0;
       for(int i=0;i<n;i++)
       {
         for(int j=i+1;j<n;j++)
         {
            int result=0;
            if(adj[i][j]==0)
               result=deg[i]+deg[j];
            else
               result=deg[i]+deg[j]-1;
            ans=Math.max(ans,result);
         }
       }
       return ans;
    }
}