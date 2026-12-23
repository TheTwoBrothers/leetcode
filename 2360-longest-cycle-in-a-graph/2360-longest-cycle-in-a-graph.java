class Solution {
    public int longestCycle(int[] edges) {
        int n=edges.length;
        int vis[]=new int[n];

        Queue<Integer>q=new LinkedList<>();
        int ans=-1;
        for(int i=0;i<n;i++)
        {
            if(vis[i]!=0)
               continue;

            q.add(i);
            int loop=1;
            HashMap<Integer,Integer>map=new HashMap<>();
            while(!q.isEmpty())
            {

                int node= q.poll();
                 map.put(node,loop);
                vis[node]=1;
                if(edges[node]==-1)
                   break;
                if(vis[edges[node]]==1&&map.containsKey(edges[node]))
                {
                     ans=Math.max(ans,loop-map.get(edges[node])+1);
                    
                }     
                else if(vis[edges[node]]==0)
                {
                    q.add(edges[node]);
                   
                }
                loop++;    

            }
        }
        return ans;
    }
}