class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer>sol = new ArrayList<>();

        fun(nums,target,result,sol,0,0);

        return result;
        
    }
   public void fun(int[] nums, int target, List<List<Integer>> result, List<Integer>sol,int i,int sum){
        if(sum == target){
            result.add(new ArrayList<>(sol));
            return;
        }

        for(int j=i ;j<nums.length;j++){
            if(sum>target){
            return;
            }
            sol.add(nums[j]);
        fun(nums,target,result,sol,j,sum+nums[j]);
        sol.remove(sol.size()-1);
        }

    
    }
}
