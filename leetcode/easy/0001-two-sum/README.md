# Two Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array of integers `nums` and an integer `target`, return *indices of the two numbers such that they add up to `target`*.

You may assume that each input would have ***exactly *one solution**, and you may not use the* same* element twice.

You can return the answer in any order.

 

Original
Java
 **Example 1:** 

 **Input:** `nums = [2,7,11,15], target = 9`

 **Output:** `[0,1]`

 **Explanation:** 

The sum of `nums[0]` and `nums[1]` is `2 + 7 = 9`, which equals the target. Therefore, the indices `[0, 1]` are returned.

 **Example 2:** 

 **Input:** `nums = [3,2,4], target = 6`

 **Output:** `[1,2]`

 **Explanation:** 

The sum of `nums[1]` and `nums[2]` is `2 + 4 = 6`, which equals the target. Therefore, the indices `[1, 2]` are returned.

 **Example 3:** 

 **Input:** `nums = [3,3], target = 6`

 **Output:** `[0,1]`

 **Explanation:** 

The sum of `nums[0]` and `nums[1]` is `3 + 3 = 6`, which equals the target. Therefore, the indices `[0, 1]` are returned.

 

 **Constraints:** 

- `2 <= nums.length <= 104`
- `-109 <= nums[i] <= 109`
- `-109 <= target <= 109`
- **Only one valid answer exists.** 

 

 **Follow-up:** Can you come up with an algorithm that is less than `O(n2)` time complexity?

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 99.37%)  
**Memory:** 46.8 MB (beats 24.96%)  
**Submitted:** 2026-12-24T04:20:30.282Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/two-sum/)