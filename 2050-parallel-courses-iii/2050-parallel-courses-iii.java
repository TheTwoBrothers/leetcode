class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {

     List<Integer>adj[]=new List[n+1];
      for(int i=1;i<=n;i++)
         adj[i]=new ArrayList<>();
       int dp[]=new int[n+1];
       int indeg[]=new int[n+1];
       for(int i=0;i<relations.length;i++)
       {
            int u=relations[i][0];
            int v=relations[i][1];

            indeg[v]++;
            adj[u].add(v);
            
       }
       Queue<Integer>q=new LinkedList<>();

       for(int i=1;i<=n;i++)
       {
          if(indeg[i]==0)
          {
            q.add(i);
            dp[i]=time[i-1];
          }
       }
       while(!q.isEmpty())
       {
          int course=q.poll();
          for(int i=0;i<adj[course].size();i++)
          {
               indeg[adj[course].get(i)]--;
               dp[adj[course].get(i)]=Math.max(dp[adj[course].get(i)],time[adj[course].get(i)-1]+dp[course]);
               if(indeg[adj[course].get(i)]==0)
                  q.add(adj[course].get(i));
          }
         
       }
       int ans=0;
       for(int i=1;i<=n;i++)
       {
          ans=Math.max(ans,dp[i]);
       }
       return ans;
         
    }
}