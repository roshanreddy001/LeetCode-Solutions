# [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Heap%20%2F%20Priority%20Queue-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Heap / Priority Queue |
| **Secondary Topics** | `Sorting`, `Recursion`, `Arrays` |
| **LeetCode Tags** | `Array` · `Divide and Conquer` · `Sorting` · `Heap (Priority Queue)` · `Quickselect` |
| **Solution File** | [`0215-kth-largest-element-in-an-array.java`](./0215-kth-largest-element-in-an-array.java) |

---

## Problem Description

Given an integer array `nums` and an integer `k`, return *the* `k^(th)` *largest element in the array*.

Note that it is the `k^(th)` largest element in the sorted order, not the `k^(th)` distinct element.

Can you solve it without sorting?

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [3,2,1,5,6,4], k = 2
Output: 5
```

**Example 2:**

```text
Input: nums = [3,2,3,1,2,4,5,5,6], k = 4
Output: 4
```

### Raw Sample Test Cases
```text
[3,2,1,5,6,4]
2
---
[3,2,3,1,2,4,5,5,6]
4
```

## Constraints

- `1 <= k <= nums.length <= 10^(5)`
- - `-10^(4) <= nums[i] <= 10^(4)`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n log n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 30 ms (Beats 94.6%) |
| **Memory** | 75.4 MB (Beats 23.7%) |
| **Language** | Java |
| **Synced At** | 2026-12-25T14:48:10.424Z |

---

[← Back to Repository Dashboard](../../../README.md)
