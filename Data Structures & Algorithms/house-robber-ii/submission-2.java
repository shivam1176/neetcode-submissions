class Solution {
    private int []memo;
    public int rob(int[] nums) {
       
        if(nums.length ==1)return nums[0];
        int n=nums.length;
         memo = new int[n];
         Arrays.fill(memo,-1);
         int case1 =dfs(0,n-2,nums);
         Arrays.fill(memo,-1);
         int case2=dfs(1,n-1,nums);
        return Math.max(case1,case2);
        
    }

    public int dfs(int i,int n,int []nums){
        if(i>n){
            return 0;
        }
        if(memo[i]!=-1){
            return memo[i];
        }

        memo[i]= Math.max(dfs(i+1,n,nums),nums[i]+dfs(i+2,n,nums));

        return memo[i];



    }
}
