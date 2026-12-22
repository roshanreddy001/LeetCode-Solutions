# [704. Binary Search](https://leetcode.com/problems/binary-search/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Binary%20Search-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Binary Search |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Binary Search` |
| **Solution File** | [`0704-binary-search.java`](./0704-binary-search.java) |

---

## Problem Description

Given an array of integers `nums` which is sorted in ascending order, and an integer `target`, write a function to search `target` in `nums`. If `target` exists, then return its index. Otherwise, return `-1`.

You must write an algorithm with `O(log n)` runtime complexity.

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [-1,0,3,5,9,12], target = 9
Output: 4
Explanation: 9 exists in nums and its index is 4
```

**Example 2:**

```text
Input: nums = [-1,0,3,5,9,12], target = 2
Output: -1
Explanation: 2 does not exist in nums so return -1
```

### Raw Sample Test Cases
```text
[-1,0,3,5,9,12]
9
---
[-1,0,3,5,9,12]
2
```

## Constraints

- `1 <= nums.length <= 10^(4)`
- - `-10^(4) < nums[i], target < 10^(4)`
- - All the integers in `nums` are **unique**.
- - `nums` is sorted in ascending order.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(log n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 48.2 MB (Beats 5.3%) |
| **Language** | Java |
| **Synced At** | 2026-12-22T09:57:05.185Z |

---

[← Back to Repository Dashboard](../../../README.md)
