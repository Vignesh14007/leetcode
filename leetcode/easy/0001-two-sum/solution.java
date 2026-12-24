class Solution {
    public int[] twoSum(int[] nums, int target) {
    // for(int i=1;i<nums.length;i++){
    //     for(int j=i;j<nums.length;j++){
    //         int temp = nums[j-i]+nums[j];
    //         if(temp == target){
    //             return new int[]{j-i,j};
    //         }
    //     }
    // }
    // return new int[]{};

    HashMap<Integer , Integer > mp = new HashMap<>();

    int[] res = new int[2];

    for(int i=0;i<nums.length;i++){
        int ans = target -nums[i];
        if(mp.containsKey(ans)){
            res[0] = mp.get(ans);
            res[1] = i;
            return res;
        }
        else{
            mp.put(nums[i],i);
        }
    }
    return new int []{};
    }
}