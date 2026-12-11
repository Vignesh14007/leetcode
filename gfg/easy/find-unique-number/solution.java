class Solution {
    public int findUnique(int[] arr) {
        // code here
        int result = 0 ;
        
        for(int n : arr) {
            result =result ^ n;
        }
        
        return result;
    }
}