# [643. Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Sliding%20Window-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Sliding Window |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Sliding Window` |
| **Solution File** | [`0643-maximum-average-subarray-i.java`](./0643-maximum-average-subarray-i.java) |

---

## Problem Description

You are given an integer array `nums` consisting of `n` elements, and an integer `k`.

Find a contiguous subarray whose **length is equal to** `k` that has the maximum average value and return *this value*. Any answer with a calculation error less than `10^(-5)` will be accepted.

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
```

**Example 2:**

```text
Input: nums = [5], k = 1
Output: 5.00000
```

### Raw Sample Test Cases
```text
[1,12,-5,-6,50,3]
4
---
[5]
1
```

## Constraints

- `n == nums.length`
- - `1 <= k <= n <= 10^(5)`
- - `-10^(4) <= nums[i] <= 10^(4)`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 3 ms |
| **Memory** | 69.3 MB |
| **Language** | Java |
| **Synced At** | 2026-12-06T06:28:57.231Z |

---

[← Back to Repository Dashboard](../../../README.md)
