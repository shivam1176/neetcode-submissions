class Solution {
    List<List<Integer>>result = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> arr = new ArrayList<>();

        backtrack(1,n,k,arr);

        return result;
       
    }

   public void backtrack(int i,int n,int k, List<Integer>arr){
        if(k==0){
            result.add(new ArrayList<>(arr));
            return;
        }
        if(i>n){
            return ;
        }
        for(int j=i;j<=n;j++){
        arr.add(j);
        backtrack(j+1,n,k-1,arr);
        arr.remove(arr.size()-1);

        }

        // arr.add(i);
        // backtrack(i+1,n,k-1,arr);
        // arr.remove(arr.size()-1);
        // backtrack(i+1,n,k,arr);
        
    }



}