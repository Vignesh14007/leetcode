    class Solution {
        void nextPermutation(int[] arr) {
            // code here
            int n=arr.length;
            int i=n-2;
            while(i>=0 && arr[i]>=arr[i+1]){
                i--;
            }
            if(i>=0){
                int j=n-1;
                while(arr[j]<=arr[i]){
                    j--;
                }
                swap(arr,i,j);
            }
            reverse(arr,i+1,n-1);
        }
        private void swap(int[] nums,int i,int j){
            int t=nums[i];
            nums[i]=nums[j];
            nums[j]=t;
        }
        
        private void reverse(int[] nums,int s,int e){
            while(s<e){swap(nums,s,e); s++; e--;}
        }
    }