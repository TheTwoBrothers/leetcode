class Solution {

    public int[] topo(List<Integer>[] adj, int indeg[], int n)
    {
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++)
        {
            if(indeg[i] == 0)
                q.add(i);
        }

        int ans[] = new int[n];
        int k = 0;

        while(!q.isEmpty())
        {
            int node = q.poll();
            ans[k++] = node;

            for(int next : adj[node])
            {
                indeg[next]--;

                if(indeg[next] == 0)
                    q.add(next);
            }
        }

        if(k != n)
            return new int[]{};

        return ans;
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for(int i = 0; i < n; i++)
        {
            if(group[i] == -1)
                group[i] = m++;
        }

        List<Integer>[] adj = new ArrayList[n];
        List<Integer>[] groupAdj = new ArrayList[m];

        for(int i = 0; i < n; i++)
            adj[i] = new ArrayList<>();

        for(int i = 0; i < m; i++)
            groupAdj[i] = new ArrayList<>();

        int indeg[] = new int[n];
        int groupIndeg[] = new int[m];

        for(int i = 0; i < n; i++)
        {
            for(int j : beforeItems.get(i))
            {
                adj[j].add(i);
                indeg[i]++;

                if(group[i] != group[j])
                {
                    groupAdj[group[j]].add(group[i]);
                    groupIndeg[group[i]]++;
                }
            }
        }

        int itemOrder[] = topo(adj, indeg, n);
        int groupOrder[] = topo(groupAdj, groupIndeg, m);

        if(itemOrder.length == 0 || groupOrder.length == 0)
            return new int[]{};

        List<Integer>[] map = new ArrayList[m];

        for(int i = 0; i < m; i++)
            map[i] = new ArrayList<>();

        for(int i = 0; i < n; i++)
            map[group[itemOrder[i]]].add(itemOrder[i]);

        int ans[] = new int[n];
        int k = 0;

        for(int i = 0; i < m; i++)
        {
            int g = groupOrder[i];

            for(int j : map[g])
                ans[k++] = j;
        }

        return ans;
    }
}