# [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Binary%20Search-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Binary Search |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Binary Search` |
| **Solution File** | [`0033-search-in-rotated-sorted-array.java`](./0033-search-in-rotated-sorted-array.java) |

---

## Problem Description

There is an integer array `nums` sorted in ascending order (with **distinct** values).

Prior to being passed to your function, `nums` is **possibly left rotated** at an unknown index `k` (`1 <= k < nums.length`) such that the resulting array is `[nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]` (**0-indexed**). For example, `[0,1,2,4,5,6,7]` might be left rotated by `3` indices and become `[4,5,6,7,0,1,2]`.

Given the array `nums` **after** the possible rotation and an integer `target`, return *the index of*`target`*if it is in*`nums`*, or*`-1`*if it is not in*`nums`.

You must write an algorithm with `O(log n)` runtime complexity.

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [4,5,6,7,0,1,2], target = 0
Output: 4
```

**Example 2:**

```text
Input: nums = [4,5,6,7,0,1,2], target = 3
Output: -1
```

**Example 3:**

```text
Input: nums = [1], target = 0
Output: -1
```

### Raw Sample Test Cases
```text
[4,5,6,7,0,1,2]
0
---
[4,5,6,7,0,1,2]
3
---
[1]
0
```

## Constraints

- `1 <= nums.length <= 5000`
- - `-10^(4) <= nums[i] <= 10^(4)`
- - All values of `nums` are **unique**.
- - `nums` is an ascending array that is possibly rotated.
- - `-10^(4) <= target <= 10^(4)`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n log n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 0 ms |
| **Memory** | 42.9 MB |
| **Language** | Java |
| **Synced At** | 2026-12-06T06:29:11.263Z |

---

[← Back to Repository Dashboard](../../../README.md)
