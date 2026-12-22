class Solution {
    HashSet<List<Integer>>map;
    int vis[];
    void help(int n,int nums[],List<Integer>ls)
    {
        if(n==nums.length)
        {
            List<Integer>list=new ArrayList<>(ls);
            map.add(list);
            return ;
        }
        if(n>nums.length)
           return ;
        
        
            for(int j=0;j<nums.length;j++)
            {
                if(vis[j]==1)
                   continue;
                 vis[j]=1;
                ls.add(nums[j]);
                help(n+1,nums,ls);
                vis[j]=0;
                ls.remove(ls.size()-1);
            }
      
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        map=new HashSet<>();
        vis=new int[nums.length];
        help(0,nums,new ArrayList<>());
        List<List<Integer>>ans=new ArrayList<>(map);
        return ans;
    }
}