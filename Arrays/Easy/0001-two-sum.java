// Problem: 1. Two Sum
// URL: https://leetcode.com/problems/two-sum/
// Difficulty: Easy
// Primary Topic: Arrays
// Secondary Topics: Hashing
// LeetCode Tags: Array, Hash Table
// Language: Java
// Performance: Runtime: 3 ms (59.9%) Memory: 46.4 MB (80.0%)
// Synced At: 2026-12-01T11:29:38.575Z


import java.util.HashMap;
class Solution{
public int[] twoSum(int[] nums,int target){
HashMap<Integer,Integer> map=new HashMap<>();
for(int i=0;i<nums.length;i++){
int complement=target-nums[i];
if(map.containsKey(complement)){
return new int[]{map.get(complement),i};
}
map.put(nums[i],i);
}
return new int[]{};
}
}
