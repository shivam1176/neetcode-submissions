class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer,Integer> set = new HashMap<>();
        for (int i=0;i<numbers.length;i++){
            if(set.containsKey(target-numbers[i])){
                return new int []{set.get(target-numbers[i]), i+1};
            }
            set.put(numbers[i],i+1);
        }
        return new int[0];
    }
}