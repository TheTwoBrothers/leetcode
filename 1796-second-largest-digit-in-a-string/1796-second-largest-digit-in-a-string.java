class Solution {
    public int secondHighest(String s) {
        int small =-1;
        int secSmall =-1;

        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch>='0'&&ch<='9')
            {
                if(small<ch-'0')
                {
                    secSmall=small;
                    small=ch-'0';
                }
                else if(secSmall<ch-'0'&&small>ch-'0')
                {
                    secSmall=ch-'0';
                }
            }
        }
        return secSmall;

    }
}