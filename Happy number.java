class Solution {
    public boolean isHappy(int n) {
        int d=0;
        int a=0;
        
       
        while(n != 1 &&  n!= 4){

            int ans=0;
            while(n>0){
               d=n%10;
               ans+=d*d;
               n=n/10;
               
            }
            n=ans;

            }
            return n==1;

        }
        
    }