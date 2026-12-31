class Solution {
    
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        List<Integer>arr= new ArrayList<>();
        fun(nums,arr,result,new boolean[nums.length]);
        return result;

        
    }
    public void fun(int []nums,List<Integer>arr,List<List<Integer>>result,boolean[]pick){
        if(arr.size()==nums.length){
            result.add(new ArrayList<>(arr));
        }
        for(int i=0;i<nums.length;i++){
            if(!pick[i]){
            arr.add(nums[i]);
            pick[i]=true;
            fun(nums,arr,result,pick);
            arr.remove(arr.size()-1);
            pick[i]=false;
            }
            
        }
    }
}


