class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>set = new HashSet<>();
        for(int num:nums){
            set.add(num);

        }
        int ans=0;
        for(int num:nums){
            if(!set.contains(num-1)){
                int l=0;
                while(set.contains(num+l)){
                    l++;
                }
                ans=Math.max(ans,l);

            }
        }
        return ans;
        
    }
}
