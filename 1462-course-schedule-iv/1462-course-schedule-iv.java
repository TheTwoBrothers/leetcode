class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        int n = prerequisites.length;
        HashSet<Integer> set[] = new HashSet[numCourses];
        HashSet<Integer> check[] = new HashSet[numCourses];
        for(int i = 0; i < numCourses; i++)
        {
            set[i] = new HashSet<>();
            check[i] = new HashSet<>();
        }
        for(int i = 0; i < n; i++)
        {
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];
            set[v].add(u);
        }
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < numCourses; i++)
        {
            if(set[i].isEmpty())
                q.add(i);
        }

        while(!q.isEmpty())
        {
            int course = q.poll();

            for(int i = 0; i < numCourses; i++)
            {
                if(set[i].contains(course))
                {
                    set[i].remove(course);

                    if(set[i].isEmpty())
                        q.add(i);

                    check[i].add(course);

                    for(int j : check[course])
                    {
                        check[i].add(j);
                    }
                }
            }
        }

        List<Boolean> ans = new ArrayList<>();

        for(int i = 0; i < queries.length; i++)
        {
            int u = queries[i][0];
            int v = queries[i][1];

            ans.add(check[v].contains(u));
        }

        return ans;
    }
}