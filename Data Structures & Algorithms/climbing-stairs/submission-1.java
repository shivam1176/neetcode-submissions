class Solution {
     int dp[];
    public int climbStairs(int n) {
        dp= new int[n+1];
        for (int i = 0; i <= n; i++) {
            dp[i] = -1;
        }
       return fun(n);
        
    }
   public int  fun(int n){
        if(n<=2){
            return n;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        
       return dp[n]= fun(n-1)+fun(n-2);


    }

    
}
