class Solution {
    public int minLights(int[] lights) {
       int n=lights.length;
       boolean light[]=new boolean[n];
       int idx=-1; 
       int max=-1;
       for(int i=0;i<n;i++)
       {
            int v=lights[i];
            if(v!=0)
            {
                max=Math.max(max,Math.min(n-1,i+v));
            }
            if(max>=i)
            {
                light[i]=true;
            }
            else
            {
                max=-1;
            }
       }
       int min=n;   
       for(int i=n-1;i>=0;i--)
       {
            int v=lights[i];
            if(v!=0)
            {
                min=Math.min(min,Math.max(0,i-v));
            }
            if(min<=i)
            {
                light[i]=true;
            }
            else
            {
                min=n;
            }
       } 

       int ans=0;
       int count=0;
       for(int i=0;i<n;i++)
       {
          if(light[i])
          {
             ans+=(int)Math.ceil(1.0*count/3);
             count=0;
          }
          else
          count++;
            
       }
       ans+=(int)Math.ceil(1.0*count/3);
       return ans;

    }
}