class Solution {
    public int numberOfGoodPartitions(int[] nums) {
        int mod=1000000007;
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=nums.length;

        for(int i=0;i<n;i++)
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);

        int cuts=0;
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<n-1;i++)
        {
            int key=nums[i];
            set.add(key);
            map.put(key,map.get(key)-1);
            if(map.get(key)==0)
            {
                set.remove(key);
                if(set.isEmpty())
                   cuts++;
            }
           
        }
        
        long ans=1;
        for(int i=1;i<=cuts;i++)
        {
            ans=(ans*2)%mod;
        } 
        return (int)ans;   
    }
}