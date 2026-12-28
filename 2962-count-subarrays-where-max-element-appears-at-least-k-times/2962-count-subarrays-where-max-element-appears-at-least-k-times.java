class Solution {
    public long countSubarrays(int[] nums, int k) {
        int max=-1;
        int n=nums.length;
        for(int i=0;i<n;i++)max=Math.max(max,nums[i]);

        int count=0;

        int l=0;
        long ans=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]==max)
               count++;
            
            while(count>=k)
            {

                ans+=n-i;
                if(nums[l]==max)
                   count--;
                l++;
            }

        }
        return ans;
    }
}