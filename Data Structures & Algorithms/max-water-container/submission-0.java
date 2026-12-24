class Solution {
    public int maxArea(int[] heights) {
        int i=0,j=heights.length-1;
        int volume=0;
        while(i<j){


             volume = Math.max(volume,Math.min(heights[i],heights[j])*(j-i));

            if(heights[i]<heights[j]){
                i++;
            }
            else{
                j--;
            }

        }
        return volume;
        
    }
}
