class Solution {
    public int flipLights(int n, int presses) {
        if(n==1)
          return 2;
        if(n==2)
        {
            if(presses==1)
              return 3;
            return 4;  
        }
        if(presses==1)
           return 4;
        else if(presses==2)
          return 7;

          return 8;     

    }
}