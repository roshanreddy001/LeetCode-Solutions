# [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Two%20Pointers-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Two Pointers |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Two Pointers` |
| **Solution File** | [`0283-move-zeroes.java`](./0283-move-zeroes.java) |

---

## Problem Description

Given an integer array `nums`, move all `0`'s to the end of it while maintaining the relative order of the non-zero elements.

**Note** that you must do this in-place without making a copy of the array.

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [0,1,0,3,12]
Output: [1,3,12,0,0]
```

**Example 2:**

```text
Input: nums = [0]
Output: [0]
```

### Raw Sample Test Cases
```text
[0,1,0,3,12]
---
[0]
```

## Constraints

- `1 <= nums.length <= 10^(4)`
- - `-2^(31) <= nums[i] <= 2^(31) - 1`

**Follow up:** Could you minimize the total number of operations done?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 2 ms (Beats 97.8%) |
| **Memory** | 47.1 MB (Beats 72.9%) |
| **Language** | Java |
| **Synced At** | 2026-12-27T02:03:00.726Z |

## Hints
<details>
<summary>Hint 1</summary>

**In-place** means we should not be allocating any space for extra array. But we are allowed to modify the existing array. However, as a first step, try coming up with a solution that makes use of additional space. For this problem as well, first apply the idea discussed using an additional array and the in-place solution will pop up eventually.

</details>

<details>
<summary>Hint 2</summary>

A **two-pointer** approach could be helpful here. The idea would be to have one pointer for iterating the array and another pointer that just works on the non-zero elements of the array.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
