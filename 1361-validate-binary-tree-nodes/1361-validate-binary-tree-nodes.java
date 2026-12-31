class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        List<Integer>adj[]=new List[n];

        for(int i=0;i<n;i++) adj[i]=new ArrayList<>();
        int indeg[]=new int[n];

        for(int i=0;i<n;i++)
        {
            adj[i].add(leftChild[i]);
            adj[i].add(rightChild[i]);
            if(leftChild[i]!=-1)
               indeg[leftChild[i]]++;
            if(rightChild[i]!=-1)
                indeg[rightChild[i]]++;
        }

        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<n;i++)
        {
                if(indeg[i]>1)
                   return false;
                if(indeg[i]==0)
                   q.add(i);          
        }
        if(q.size()!=1)
           return false;

        int count=0;

        while(!q.isEmpty())
        {
            int len=q.size();
            for(int i=0;i<len;i++)
            {
            int node=q.poll();
                count++;
                if(adj[node].size()>2)
                    return false;
                int left=adj[node].get(0);    
                int right=adj[node].get(1); 
                if(left!=-1)
                   q.add(left);
                if(right!=-1)
                   q.add(right);   

                   
            }

        }   
        return count==n;
    }
}