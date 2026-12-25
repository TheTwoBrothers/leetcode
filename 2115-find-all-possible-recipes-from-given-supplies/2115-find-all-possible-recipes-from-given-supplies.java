class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        int n=ingredients.size();
        HashSet<String> set[] = new HashSet[n];

        for(int i = 0; i < n; i++)
        {
            set[i] = new HashSet<>();
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<ingredients.get(i).size();j++)
            {
                set[i].add(ingredients.get(i).get(j));
            }
        }
        Queue<String>q=new LinkedList<>();
        List<String>ans=new ArrayList<>();

        for(int j=0;j<supplies.length;j++)
        {
            String supplie=supplies[j];
            for(int i=0;i<n;i++)
            {
                if(set[i].contains(supplie))
                {
                    set[i].remove(supplie);
                    if(set[i].isEmpty())
                    {
                        q.add(recipes[i]);
                    }
                }
            }
        }
        while(!q.isEmpty())
        {
            String supplie=q.poll();
            ans.add(supplie);
            for(int i=0;i<n;i++)
            {
                if(set[i].contains(supplie))
                {
                    set[i].remove(supplie);
                    if(set[i].isEmpty())
                    {
                        q.add(recipes[i]);
                    }
                }
            }

        }
        return ans; 
    }
}