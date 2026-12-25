# [75. Sort Colors](https://leetcode.com/problems/sort-colors/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Two%20Pointers-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Two Pointers |
| **Secondary Topics** | `Sorting`, `Arrays` |
| **LeetCode Tags** | `Array` · `Two Pointers` · `Sorting` · `Quicksort` · `Bubble Sort` |
| **Solution File** | [`0075-sort-colors.java`](./0075-sort-colors.java) |

---

## Problem Description

You are given an array `nums` with `n` objects colored red, white, or blue, sort them **in-place**so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.

You must solve this problem without using the library's sort function.

## Examples & Test Cases

**Example 1:**

**Input:** nums = [2,0,2,1,1,0]

**Output:** [0,0,1,1,2,2]

**Explanation:**

The array has two 0s, two 1s, and two 2s. Sorting them in-place places all 0s first, then all 1s, then all 2s.

**Example 2:**

**Input:** nums = [2,0,1]

**Output:** [0,1,2]

**Explanation:**

The array has one each of 0, 1, and 2, arranged in-place in the order 0, 1, 2.

### Raw Sample Test Cases
```text
[2,0,2,1,1,0]
---
[2,0,1]
```

## Constraints

- `n == nums.length`
- - `1 <= n <= 300`
- - `nums[i]` is either 0, 1, or 2.

**Follow up:** Could you come up with a one-pass algorithm using only constant extra space?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n log n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 3 ms (Beats 7.1%) |
| **Memory** | 42.9 MB (Beats 53.1%) |
| **Language** | Java |
| **Synced At** | 2026-12-25T14:52:21.466Z |

## Hints
<details>
<summary>Hint 1</summary>

A rather straight forward solution is a two-pass algorithm using counting sort.

</details>

<details>
<summary>Hint 2</summary>

Iterate the array counting number of 0's, 1's, and 2's.

</details>

<details>
<summary>Hint 3</summary>

Overwrite array with the total number of 0's, then 1's and followed by 2's.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
