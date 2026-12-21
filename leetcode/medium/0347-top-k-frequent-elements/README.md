# Top K Frequent Elements

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` and an integer `k`, return *the* `k` *most frequent elements*. You may return the answer in **any order**.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,1,1,2,2,3], k = 2

 **Output:** [1,2]

 **Example 2:** 

 **Input:** nums = [1], k = 1

 **Output:** [1]

 **Example 3:** 

 **Input:** nums = [1,2,1,2,1,2,3,1,3,2], k = 2

 **Output:** [1,2]

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-104 <= nums[i] <= 104`
- `k` is in the range `[1, the number of unique elements in the array]`.
- It is **guaranteed** that the answer is **unique**.

 

 **Follow up:** Your algorithm's time complexity must be better than `O(n log n)`, where n is the array's size.

## Solution

**Language:** Java  
**Runtime:** 15 ms (beats 61.35%)  
**Memory:** 47.3 MB (beats 32.63%)  
**Submitted:** 2026-12-21T05:41:15.399Z  

```java
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        ArrayList<Map.Entry<Integer,Integer>>  arr = new ArrayList<>(map.entrySet());

        arr.sort((a,b)-> Integer.compare(b.getValue(),a.getValue()));

        int[] last = new int[k];
        for(int i=0;i<k;i++){
            last[i]=arr.get(i).getKey();
        }

        return last;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/top-k-frequent-elements/)