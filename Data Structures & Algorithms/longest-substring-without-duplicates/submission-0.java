class Solution {
    public int lengthOfLongestSubstring(String s) {
        int count=0;
        int l=0;
        char []carr =  s.toCharArray();
        HashMap<Character,Integer>map = new HashMap();
        for(int r=0;r<carr.length;r++){
            if(map.containsKey(carr[r])){
               int x= map.get(carr[r]);
               l = Math.max(l, x + 1);
                map.remove(carr[r]);
                map.put(carr[r],r);
            }else{
                 map.put(carr[r],r);
                 
            }
            count=Math.max(count,r-l+1);
        }
        return count;      
    }
}
