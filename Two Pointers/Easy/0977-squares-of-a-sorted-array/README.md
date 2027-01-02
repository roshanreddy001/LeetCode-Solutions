# [977. Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Two%20Pointers-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Two Pointers |
| **Secondary Topics** | `Sorting`, `Arrays` |
| **LeetCode Tags** | `Array` · `Two Pointers` · `Sorting` |
| **Solution File** | [`0977-squares-of-a-sorted-array.java`](./0977-squares-of-a-sorted-array.java) |

---

## Problem Description

Given an integer array `nums` sorted in **non-decreasing** order, return *an array of **the squares of each number** sorted in non-decreasing order*.

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]
Explanation: After squaring, the array becomes [16,1,0,9,100].
After sorting, it becomes [0,1,9,16,100].
```

**Example 2:**

```text
Input: nums = [-7,-3,2,3,11]
Output: [4,9,9,49,121]
```

### Raw Sample Test Cases
```text
[-4,-1,0,3,10]
---
[-7,-3,2,3,11]
```

## Constraints

- `1 10^(4)`
- - `-10^(4) <= nums[i] <= 10^(4)`
- - `nums` is sorted in **non-decreasing** order.

**Follow up:** Squaring each element and sorting the new array is very trivial, could you find an `O(n)` solution using a different approach?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n log n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 10 ms (Beats 38.9%) |
| **Memory** | 47.2 MB (Beats 25.3%) |
| **Language** | Java |
| **Synced At** | 2027-01-02T01:41:20.951Z |

---

[← Back to Repository Dashboard](../../../README.md)
