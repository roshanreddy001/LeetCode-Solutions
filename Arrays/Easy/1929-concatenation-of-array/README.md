# [1929. Concatenation of Array](https://leetcode.com/problems/concatenation-of-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Arrays-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Arrays |
| **Secondary Topics** | None |
| **LeetCode Tags** | `Array` · `Simulation` |
| **Solution File** | [`1929-concatenation-of-array.java`](./1929-concatenation-of-array.java) |

---

## Problem Description

Given an integer array `nums` of length `n`, you want to create an array `ans` of length `2n` where `ans[i] == nums[i]` and `ans[i + n] == nums[i]` for `0 <= i < n` (**0-indexed**).

Specifically, `ans` is the **concatenation** of two `nums` arrays.

Return *the array*`ans`.

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [1,2,1]
Output: [1,2,1,1,2,1]
Explanation: The array ans is formed as follows:
- ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
- ans = [1,2,1,1,2,1]
```

**Example 2:**

```text
Input: nums = [1,3,2,1]
Output: [1,3,2,1,1,3,2,1]
Explanation: The array ans is formed as follows:
- ans = [nums[0],nums[1],nums[2],nums[3],nums[0],nums[1],nums[2],nums[3]]
- ans = [1,3,2,1,1,3,2,1]
```

### Raw Sample Test Cases
```text
[1,2,1]
---
[1,3,2,1]
```

## Constraints

- `n == nums.length`
- - `1 <= n <= 1000`
- - `1 <= nums[i] <= 1000`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 2 ms (Beats 9.9%) |
| **Memory** | 46.5 MB (Beats 68.4%) |
| **Language** | Java |
| **Synced At** | 2026-12-21T12:41:48.054Z |

## Hints
<details>
<summary>Hint 1</summary>

Build an array of size 2 * n and assign nums[i] to ans[i] and ans[i + n]

</details>

---

[← Back to Repository Dashboard](../../../README.md)
