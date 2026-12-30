class Solution {
    public void rotate(int[] nums, int k) {
         int n=nums.length;
         k=k%nums.length;

         reverse(nums,0,n-k-1);
         reverse(nums,k-n,n-1);
         reverse(nums,0,n-1);
    }
    public static void reverse(int[] arr,int s,int e){
        while(s<e){
            int t=arr[s];
            arr[s]=arr[e];
            arr[e]=t;
            s++;
            e--;
        }
    }
    
}