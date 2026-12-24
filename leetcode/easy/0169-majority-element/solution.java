class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        // Arrays.sort(nums);
        // return nums[nums.length/2];

        int x = 0, c = 0;
        for (int num : nums) {
            if (c == 0) x = num;
            c += (num == x) ? 1 : -  1   ;
        }
        return x;
    }
}