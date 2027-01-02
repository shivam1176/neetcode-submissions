class Solution {
    public int maxSubArray(int[] nums) {
        int maxsum = nums[0],currSum=0;
        for(int num :nums){
            if(currSum<0){
                currSum=0;
            }
            currSum+=num;
            maxsum=Math.max(maxsum,currSum);
        }
        return maxsum;
        
    }
}
