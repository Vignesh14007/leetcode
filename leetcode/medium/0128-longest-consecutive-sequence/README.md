# Longest Consecutive Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an unsorted array of integers `nums`, return *the length of the longest consecutive elements sequence.* 

You must write an algorithm that runs in `O(n)` time.

 

Original
Java
 **Example 1:** 

```
Input: nums = [100,4,200,1,3,2]
Output: 4
Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.

```

 **Example 2:** 

```
Input: nums = [0,3,7,2,5,8,4,6,0,1]
Output: 9

```

 **Example 3:** 

```
Input: nums = [1,0,1,2]
Output: 3

```

 

 **Constraints:** 

- `0 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`

## Solution

**Language:** Java  
**Runtime:** 37 ms (beats 17.95%)  
**Memory:** 95.1 MB (beats 41.58%)  
**Submitted:** 2026-12-20T18:29:10.751Z  

```java
class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> s = new HashSet<>();

        for(int i : nums){
            s.add(i);
        }
        int ml=0;
        for(int b : s){
            if(!s.contains(b-1)){
                int cn = b;
                int cl = 1;
                while(s.contains(cn+1)){
                    cn++;
                    cl++;
                }

                ml=Math.max(ml,cl);
            }
        }
        return ml;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-consecutive-sequence/)