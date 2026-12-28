class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
         List<List<Integer>> result = new ArrayList<>();
        List<Integer>sol = new ArrayList<>();
        Arrays.sort(candidates);
        fun(candidates,target,result,sol,0,0);

        return result;
        
    }
    public void fun(int[] nums, int target, List<List<Integer>> result, List<Integer>sol,int i,int sum){
        if(sum == target){
            result.add(new ArrayList<>(sol));
            return;
        }

            if(sum>target || i>=nums.length){
            return;
            }
        sol.add(nums[i]);
        fun(nums,target,result,sol,i+1,sum+nums[i]);
        sol.remove(sol.size()-1);
        while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
            i++;
        }
        fun(nums,target,result,sol,i+1,sum);


        }

    
    }


  
