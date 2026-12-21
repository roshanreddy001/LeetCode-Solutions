# [1480. Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Prefix%20Sum-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Prefix Sum |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Prefix Sum` |
| **Solution File** | [`1480-running-sum-of-1d-array.java`](./1480-running-sum-of-1d-array.java) |

---

## Problem Description

Given an array `nums`. We define a running sum of an array as `runningSum[i] = sum(nums[0]&hellip;nums[i])`.

Return the running sum of `nums`.

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [1,2,3,4]
Output: [1,3,6,10]
Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
```

**Example 2:**

```text
Input: nums = [1,1,1,1,1]
Output: [1,2,3,4,5]
Explanation: Running sum is obtained as follows: [1, 1+1, 1+1+1, 1+1+1+1, 1+1+1+1+1].
```

**Example 3:**

```text
Input: nums = [3,1,2,10,1]
Output: [3,4,6,16,17]
```

### Raw Sample Test Cases
```text
[1,2,3,4]
---
[1,1,1,1,1]
---
[3,1,2,10,1]
```

## Constraints

- `1 <= nums.length <= 1000`
- - `-10^6 <= nums[i] <= 10^6`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 44 MB (Beats 16.1%) |
| **Language** | Java |
| **Synced At** | 2026-12-21T12:44:26.286Z |

## Hints
<details>
<summary>Hint 1</summary>

Think about how we can calculate the i-th number in the running sum from the (i-1)-th number.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
